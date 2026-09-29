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
import scalafx.incubator.scene.control.richtext.RichTextIncludes.*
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

  it should "create a map with a single attribute using `of`" in {
    val attrs = StyleAttributeMap.of(StyleAttributeMap.Bold, true)
    attrs.isBold should be(true)
    attrs.get(StyleAttributeMap.Bold) should be(Some(java.lang.Boolean.TRUE))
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
    StyleAttributeMap.of(StyleAttributeMap.TextColor, jfxsp.Color.BLUE).textColor should be(Some(Color.Blue))
    StyleAttributeMap.of(StyleAttributeMap.FontFamily, "Serif").fontFamily should be(Some("Serif"))
    StyleAttributeMap.of(StyleAttributeMap.TextAlignment, jfxst.TextAlignment.RIGHT).textAlignment should be(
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

  it should "expose standard attributes with JavaFX value types" in {
    val color: StyleAttribute[jfxsp.Color]             = StyleAttributeMap.TextColor
    val alignment: StyleAttribute[jfxst.TextAlignment] = StyleAttributeMap.TextAlignment
    color.isCharacterAttribute should be(true)
    alignment.isParagraphAttribute should be(true)
    StyleAttributeMap.Bold.valueType should be(classOf[java.lang.Boolean])
  }

  it should "support custom ScalaFX attributes" in {
    val note  = StyleAttribute.character("note", classOf[String])
    val attrs = StyleAttributeMap.builder().set(note, "Hi").build()
    attrs.get(note) should be(Some("Hi"))
    StyleAttributeMap.of(note, "Hello").get(note) should be(Some("Hello"))
    note.isCharacterAttribute should be(true)
    note.name should be("note")
  }
}
