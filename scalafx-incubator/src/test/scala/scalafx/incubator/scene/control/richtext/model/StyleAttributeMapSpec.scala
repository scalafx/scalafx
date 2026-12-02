/*
 * Copyright (c) 2011-2026, ScalaFX Project
 * All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *     * Redistributions of source code must retain the above copyright
 *       notice, this list of conditions and the following disclaimer.
 *     * Redistributions in binary form must reproduce the above copyright
 *       notice, this list of conditions and the following disclaimer in the
 *       documentation and/or other materials provided with the distribution.
 *     * Neither the name of the ScalaFX Project nor the
 *       names of its contributors may be used to endorse or promote products
 *       derived from this software without specific prior written permission.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS" AND
 * ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED
 * WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE
 * DISCLAIMED. IN NO EVENT SHALL THE SCALAFX PROJECT OR ITS CONTRIBUTORS BE LIABLE
 * FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL
 * DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR
 * SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED
 * AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT
 * (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF THIS
 * SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */

package scalafx.incubator.scene.control.richtext.model

import javafx.scene.{paint as jfxsp, text as jfxst}
import jfx.incubator.scene.control.richtext.model as jfxirm
import org.scalatest.matchers.should.Matchers.*
import scalafx.scene.paint.Color
import scalafx.scene.text.TextAlignment
import scalafx.testutil.SimpleSFXDelegateSpec

class StyleAttributeMapSpec
    extends SimpleSFXDelegateSpec[jfxirm.StyleAttributeMap, StyleAttributeMap](
      classOf[jfxirm.StyleAttributeMap],
      classOf[StyleAttributeMap]
    ) {

  override protected def getScalaClassInstance: StyleAttributeMap = new StyleAttributeMap(getJavaClassInstance)

  override protected def getJavaClassInstance: jfxirm.StyleAttributeMap =
    jfxirm.StyleAttributeMap.of(jfxirm.StyleAttributeMap.BOLD, java.lang.Boolean.TRUE)

  /**
   * Compares static methods by name only. `StyleAttributeMap.of` intentionally takes a ScalaFX `StyleAttribute` with
   * a Scala value type, not a JavaFX `StyleAttribute`. A JavaFX typed overload would make calls with a JavaFX value,
   * like `of(TextColor, colorPicker.value())`, ambiguous.
   */
  override def compareStaticMethods(javaClass: Class[?], scalaClass: Class[?]): Unit = {
    def staticNames(c: Class[?]) = c.getMethods.toSeq.filter(m => java.lang.reflect.Modifier.isStatic(m.getModifiers))
      .map(_.getName).toSet
    val missing = staticNames(javaClass) -- staticNames(scalaClass) -- Set("values", "valueOf")
    assert(missing.isEmpty, "Missing Static Methods: " + missing.mkString(", "))
  }

  it should "create a map with a single attribute using `of`" in {
    val attrs = StyleAttributeMap.of(StyleAttributeMap.Bold, true)
    attrs.isBold should be(true)
    attrs.get(StyleAttributeMap.Bold) should be(Some(true))
    attrs.contains(StyleAttributeMap.Bold) should be(true)
    attrs.contains(StyleAttributeMap.Italic) should be(false)
    attrs.get(StyleAttributeMap.Italic) should be(None)
  }

  it should "build maps with the builder" in {
    val attrs = StyleAttributeMap.builder()
      .setBold(true)
      .setItalic(true)
      .setFontSize(24)
      .setFontFamily("System")
      .setTextColor(Color.Red)
      .setTextAlignment(TextAlignment.Center)
      .setParagraphDirection(ParagraphDirection.RightToLeft)
      .setTabStops(10, 20)
      .set(StyleAttributeMap.Underline, true)
      .build()

    attrs.isBold should be(true)
    attrs.isItalic should be(true)
    attrs.isUnderline should be(true)
    attrs.isStrikeThrough should be(false)
    attrs.fontSize should be(Some(24.0))
    attrs.fontFamily should be(Some("System"))
    attrs.textColor should be(Some(Color.Red))
    attrs.textAlignment should be(Some(TextAlignment.Center))
    attrs.paragraphDirection should be(Some(ParagraphDirection.RightToLeft))
    attrs.tabStops.map(_.positions) should be(Some(Seq(10.0, 20.0)))
    attrs.spaceAbove should be(None)
    attrs.attributes should have size 9
  }

  it should "create maps for boolean, numeric, color, and other attribute types" in {
    StyleAttributeMap.of(StyleAttributeMap.Italic, true).isItalic should be(true)
    StyleAttributeMap.of(StyleAttributeMap.FontSize, 24).fontSize should be(Some(24.0))
    StyleAttributeMap.of(StyleAttributeMap.TextColor, Color.Red).textColor should be(Some(Color.Red))
    StyleAttributeMap.of(StyleAttributeMap.FontFamily, "Serif").fontFamily should be(Some("Serif"))
    StyleAttributeMap.of(StyleAttributeMap.TextAlignment, TextAlignment.Right).textAlignment should be(
      Some(TextAlignment.Right)
    )
    StyleAttributeMap.builder().set(StyleAttributeMap.SpaceAbove, 3).set(StyleAttributeMap.Background, Color.Yellow)
      .build().spaceAbove should be(Some(3.0))
  }

  it should "combine maps" in {
    val bold     = StyleAttributeMap.of(StyleAttributeMap.Bold, true)
    val italic   = StyleAttributeMap.of(StyleAttributeMap.Italic, true)
    val combined = bold.combine(italic)
    combined.isBold should be(true)
    combined.isItalic should be(true)
    StyleAttributeMap.Empty.isEmpty should be(true)
  }

  it should "type standard attributes with Scala value types" in {
    val bold: StyleAttribute[Boolean]                 = StyleAttributeMap.Bold
    val size: StyleAttribute[Double]                  = StyleAttributeMap.FontSize
    val color: StyleAttribute[Color]                  = StyleAttributeMap.TextColor
    val alignment: StyleAttribute[TextAlignment]      = StyleAttributeMap.TextAlignment
    val direction: StyleAttribute[ParagraphDirection] = StyleAttributeMap.ParagraphDirection
    val stops: StyleAttribute[TabStops]               = StyleAttributeMap.TabStops
    val image: StyleAttribute[EmbeddedImage]          = StyleAttributeMap.EmbeddedImage
    val family: StyleAttribute[String]                = StyleAttributeMap.FontFamily
    Seq(bold, size, color, family).foreach(_.isCharacterAttribute should be(true))
    Seq(alignment, direction, stops).foreach(_.isParagraphAttribute should be(true))
    image.isCharacterAttribute should be(true)
    // ScalaFX members are available directly, the JavaFX value class is reported by `valueType`
    StyleAttributeMap.Bold.valueType should be(classOf[java.lang.Boolean])
    StyleAttributeMap.TextColor.valueType should be(classOf[jfxsp.Color])
  }

  it should "read values with Scala value types" in {
    val attrs = StyleAttributeMap.builder()
      .set(StyleAttributeMap.Bold, true)
      .set(StyleAttributeMap.FontSize, 14.0)
      .set(StyleAttributeMap.TextColor, Color.Red)
      .set(StyleAttributeMap.TextAlignment, TextAlignment.Justify)
      .set(StyleAttributeMap.ParagraphDirection, ParagraphDirection.LeftToRight)
      .set(StyleAttributeMap.TabStops, TabStops.of(15, 30))
      .build()
    val bold: Option[Boolean]                 = attrs.get(StyleAttributeMap.Bold)
    val size: Option[Double]                  = attrs.get(StyleAttributeMap.FontSize)
    val color: Option[Color]                  = attrs.get(StyleAttributeMap.TextColor)
    val alignment: Option[TextAlignment]      = attrs.get(StyleAttributeMap.TextAlignment)
    val direction: Option[ParagraphDirection] = attrs.get(StyleAttributeMap.ParagraphDirection)
    val stops: Option[TabStops]               = attrs.get(StyleAttributeMap.TabStops)
    bold should be(Some(true))
    size should be(Some(14.0))
    color should be(Some(Color.Red))
    alignment should be(Some(TextAlignment.Justify))
    direction should be(Some(ParagraphDirection.LeftToRight))
    stops.map(_.positions) should be(Some(Seq(15.0, 30.0)))
    attrs.get(StyleAttributeMap.Italic) should be(None)
    attrs.getBoolean(StyleAttributeMap.Bold) should be(true)
    attrs.getBoolean(StyleAttributeMap.Italic) should be(false)
    attrs.getDouble(StyleAttributeMap.FontSize, 10) should be(14.0)
    attrs.getDouble(StyleAttributeMap.SpaceAbove, 10) should be(10.0)
  }

  it should "store values as JavaFX values" in {
    val attrs = StyleAttributeMap.builder()
      .set(StyleAttributeMap.Bold, true)
      .set(StyleAttributeMap.TextColor, Color.Red)
      .set(StyleAttributeMap.TextAlignment, TextAlignment.Right)
      .build()
    attrs.delegate.get(jfxirm.StyleAttributeMap.BOLD) should be(java.lang.Boolean.TRUE)
    attrs.delegate.get(jfxirm.StyleAttributeMap.TEXT_COLOR) should be(jfxsp.Color.RED)
    attrs.delegate.get(jfxirm.StyleAttributeMap.TEXT_ALIGNMENT) should be(jfxst.TextAlignment.RIGHT)
    attrs.delegate.isBold should be(true)
  }

  it should "return standard attributes with Scala value types from `attributes`" in {
    val attrs = StyleAttributeMap.builder().setBold(true).setFontSize(12).build()
    attrs.attributes should be(Set(StyleAttributeMap.Bold, StyleAttributeMap.FontSize))
    attrs.attributes.foreach(a => attrs.contains(a) should be(true))
  }

  it should "work with JavaFX attributes" in {
    // A JavaFX attribute wrapped without conversion keeps the JavaFX value type
    val jfxBold: StyleAttribute[java.lang.Boolean] = jfxirm.StyleAttributeMap.BOLD
    jfxBold should be(StyleAttributeMap.Bold)
    val attrs = StyleAttributeMap.of(jfxBold, java.lang.Boolean.TRUE)
    attrs.get(StyleAttributeMap.Bold) should be(Some(true))
    attrs.get(jfxBold) should be(Some(java.lang.Boolean.TRUE))
  }

  it should "support custom ScalaFX attributes" in {
    val note  = StyleAttribute.character("note", classOf[String])
    val attrs = StyleAttributeMap.builder().set(note, "Hi").build()
    attrs.get(note) should be(Some("Hi"))
    StyleAttributeMap.of(note, "Hello").get(note) should be(Some("Hello"))
    note.isCharacterAttribute should be(true)
    note.name should be("note")
  }

  it should "support custom attributes with converted values" in {
    val jfxLevel = jfxirm.StyleAttribute.paragraph("level", classOf[java.lang.Integer])
    val level    = StyleAttribute.converted[Int, java.lang.Integer](jfxLevel, Integer.valueOf, _.intValue)
    val attrs    = StyleAttributeMap.of(level, 3)
    attrs.get(level) should be(Some(3))
    attrs.delegate.get(jfxLevel) should be(Integer.valueOf(3))
  }
}
