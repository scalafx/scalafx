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
import scalafx.CoreIncludes.*
import scalafx.delegate.SFXDelegate
import scalafx.scene.paint.Color
import scalafx.scene.text.TextAlignment
import scalafx.util.JavaConverters.*

import java.lang.{Boolean as JBoolean, Double as JDouble}
import scala.language.implicitConversions

object StyleAttributeMap {
  implicit def sfxStyleAttributeMap2jfx(v: StyleAttributeMap): jfxirm.StyleAttributeMap =
    if (v != null) v.delegate else null

  /** An instance with no attributes set. */
  val Empty: StyleAttributeMap = new StyleAttributeMap(jfxirm.StyleAttributeMap.EMPTY)

  /**
   * Convenience method creates the instance with a single attribute.
   *
   * {{{
   *   val bold = StyleAttributeMap.of(StyleAttributeMap.Bold, true)
   * }}}
   *
   * @param attribute the attribute, for instance, [[StyleAttributeMap.Bold]]
   * @param value     the attribute value
   * @tparam V the attribute value type
   * @return the new instance
   */
  def of[V](attribute: jfxirm.StyleAttribute[V], value: V): StyleAttributeMap =
    new StyleAttributeMap(jfxirm.StyleAttributeMap.of(attribute, value))

  /**
   * Convenience method creates the instance with a single boolean attribute.
   *
   * {{{
   *   val bold = StyleAttributeMap.of(StyleAttributeMap.Bold, true)
   * }}}
   *
   * @param attribute the boolean attribute, for instance, [[StyleAttributeMap.Bold]]
   * @param value     the attribute value
   * @return the new instance
   */
  def of(attribute: jfxirm.StyleAttribute[JBoolean], value: Boolean): StyleAttributeMap =
    of[JBoolean](attribute, JBoolean.valueOf(value))

  /**
   * Convenience method creates the instance with a single numeric attribute.
   *
   * {{{
   *   val size = StyleAttributeMap.of(StyleAttributeMap.FontSize, 24)
   * }}}
   *
   * @param attribute the numeric attribute, for instance, [[StyleAttributeMap.FontSize]]
   * @param value     the attribute value
   * @return the new instance
   */
  def of(attribute: jfxirm.StyleAttribute[JDouble], value: Double): StyleAttributeMap =
    of[JDouble](attribute, JDouble.valueOf(value))

  /**
   * Convenience method creates the instance with a single color attribute.
   *
   * {{{
   *   val red = StyleAttributeMap.of(StyleAttributeMap.TextColor, Color.Red)
   * }}}
   *
   * @param attribute the color attribute, for instance, [[StyleAttributeMap.TextColor]]
   * @param value     the attribute value
   * @return the new instance
   */
  def of(attribute: jfxirm.StyleAttribute[jfxsp.Color], value: Color): StyleAttributeMap =
    of[jfxsp.Color](attribute, value.delegate)

  /**
   * Creates a new builder.
   *
   * {{{
   *   val attributes = StyleAttributeMap.builder()
   *     .setBold(true)
   *     .setFontSize(24)
   *     .setTextColor(Color.DarkBlue)
   *     .build()
   * }}}
   */
  def builder(): Builder = new Builder(jfxirm.StyleAttributeMap.builder())

  object Builder {
    implicit def sfxBuilder2jfx(v: Builder): jfxirm.StyleAttributeMap.Builder = if (v != null) v.delegate else null
  }

  /**
   * Builder for [[StyleAttributeMap]].
   *
   * Wraps [[https://openjfx.io/javadoc/27/jfx.incubator.richtext/jfx/incubator/scene/control/richtext/model/StyleAttributeMap.Builder.html jfx.incubator.scene.control.richtext.model.StyleAttributeMap.Builder]].
   *
   * @constructor Creates a new ScalaFX `Builder` wrapping a JavaFX `Builder`.
   * @param delegate JavaFX `Builder` to be wrapped.
   */
  class Builder(override val delegate: jfxirm.StyleAttributeMap.Builder)
      extends SFXDelegate[jfxirm.StyleAttributeMap.Builder] {

    /** Creates an immutable instance of [[StyleAttributeMap]] with the attributes set by this builder. */
    def build(): StyleAttributeMap = new StyleAttributeMap(delegate.build())

    /**
     * Sets the value for the specified attribute. This method will throw an `IllegalArgumentException`
     * if the value cannot be cast to the type specified by the attribute.
     *
     * @param attribute the attribute
     * @param value     the attribute value
     * @tparam V the attribute value type
     */
    def set[V](attribute: jfxirm.StyleAttribute[V], value: V): Builder = { delegate.set(attribute, value); this }

    /**
     * Sets the value for the specified boolean attribute.
     *
     * @param attribute the attribute
     * @param value     the attribute value
     */
    def set(attribute: jfxirm.StyleAttribute[JBoolean], value: Boolean): Builder =
      set[JBoolean](attribute, JBoolean.valueOf(value))

    /**
     * Sets the value for the specified numeric attribute.
     *
     * @param attribute the attribute
     * @param value     the attribute value
     */
    def set(attribute: jfxirm.StyleAttribute[JDouble], value: Double): Builder =
      set[JDouble](attribute, JDouble.valueOf(value))

    /**
     * Sets the value for the specified color attribute.
     *
     * @param attribute the attribute
     * @param value     the attribute value
     */
    def set(attribute: jfxirm.StyleAttribute[jfxsp.Color], value: Color): Builder =
      set[jfxsp.Color](attribute, value.delegate)

    /**
     * Merges the specified attributes with the attributes in this builder.
     *
     * @param attributes the attributes to merge in
     */
    def merge(attributes: StyleAttributeMap): Builder = { delegate.merge(attributes); this }

    /** Sets the background color attribute. */
    def setBackground(color: Color): Builder = { delegate.setBackground(color); this }

    /** Sets the bold attribute. */
    def setBold(on: Boolean): Builder = { delegate.setBold(on); this }

    /** Sets the bullet attribute. */
    def setBullet(bullet: String): Builder = { delegate.setBullet(bullet); this }

    /** Sets the first line indent paragraph attribute. */
    def setFirstLineIndent(size: Double): Builder = { delegate.setFirstLineIndent(size); this }

    /** Sets the font family attribute. */
    def setFontFamily(name: String): Builder = { delegate.setFontFamily(name); this }

    /** Sets the font size attribute. */
    def setFontSize(size: Double): Builder = { delegate.setFontSize(size); this }

    /** Sets the italic attribute. */
    def setItalic(on: Boolean): Builder = { delegate.setItalic(on); this }

    /** Sets the line spacing paragraph attribute. */
    def setLineSpacing(spacing: Double): Builder = { delegate.setLineSpacing(spacing); this }

    /** Sets the paragraph direction attribute. */
    def setParagraphDirection(direction: ParagraphDirection): Builder = {
      delegate.setParagraphDirection(direction); this
    }

    /** Sets the space above paragraph attribute. */
    def setSpaceAbove(value: Double): Builder = { delegate.setSpaceAbove(value); this }

    /** Sets the space below paragraph attribute. */
    def setSpaceBelow(value: Double): Builder = { delegate.setSpaceBelow(value); this }

    /** Sets the space left paragraph attribute. */
    def setSpaceLeft(value: Double): Builder = { delegate.setSpaceLeft(value); this }

    /** Sets the space right paragraph attribute. */
    def setSpaceRight(value: Double): Builder = { delegate.setSpaceRight(value); this }

    /** Sets the strike-through attribute. */
    def setStrikeThrough(on: Boolean): Builder = { delegate.setStrikeThrough(on); this }

    /**
     * Sets the tab stops paragraph attribute.
     *
     * @param positions the tab stop positions
     * @since JavaFX 27 (incubator)
     */
    def setTabStops(positions: Double*): Builder = { delegate.setTabStops(positions: _*); this }

    /** Sets the text alignment paragraph attribute. */
    def setTextAlignment(alignment: TextAlignment): Builder = { delegate.setTextAlignment(alignment); this }

    /** Sets the text color attribute. */
    def setTextColor(color: Color): Builder = { delegate.setTextColor(color); this }

    /** Sets the underline attribute. */
    def setUnderline(on: Boolean): Builder = { delegate.setUnderline(on); this }
  }

  // Standard attributes.
  // They are JavaFX `StyleAttribute`s, use implicit conversion or `new StyleAttribute(...)` to get ScalaFX wrapper.

  /** Paragraph background color attribute. */
  val Background: jfxirm.StyleAttribute[jfxsp.Color] = jfxirm.StyleAttributeMap.BACKGROUND

  /** Bullet point paragraph attribute. */
  val Bullet: jfxirm.StyleAttribute[String] = jfxirm.StyleAttributeMap.BULLET

  /** Bold font attribute. */
  val Bold: jfxirm.StyleAttribute[JBoolean] = jfxirm.StyleAttributeMap.BOLD

  /**
   * Embedded image character attribute.
   *
   * @since JavaFX 27 (incubator)
   */
  val EmbeddedImage: jfxirm.StyleAttribute[jfxirm.EmbeddedImage] = jfxirm.StyleAttributeMap.EMBEDDED_IMAGE

  /** First line indent paragraph attribute, in pixels. */
  val FirstLineIndent: jfxirm.StyleAttribute[JDouble] = jfxirm.StyleAttributeMap.FIRST_LINE_INDENT

  /** Font family attribute. */
  val FontFamily: jfxirm.StyleAttribute[String] = jfxirm.StyleAttributeMap.FONT_FAMILY

  /** Font size attribute, in pixels. */
  val FontSize: jfxirm.StyleAttribute[JDouble] = jfxirm.StyleAttributeMap.FONT_SIZE

  /** Italic font attribute. */
  val Italic: jfxirm.StyleAttribute[JBoolean] = jfxirm.StyleAttributeMap.ITALIC

  /** Line spacing paragraph attribute. */
  val LineSpacing: jfxirm.StyleAttribute[JDouble] = jfxirm.StyleAttributeMap.LINE_SPACING

  /** Paragraph direction attribute. */
  val ParagraphDirection: jfxirm.StyleAttribute[jfxirm.ParagraphDirection] =
    jfxirm.StyleAttributeMap.PARAGRAPH_DIRECTION

  /** Space above (margin) paragraph attribute. */
  val SpaceAbove: jfxirm.StyleAttribute[JDouble] = jfxirm.StyleAttributeMap.SPACE_ABOVE

  /** Space below (margin) paragraph attribute. */
  val SpaceBelow: jfxirm.StyleAttribute[JDouble] = jfxirm.StyleAttributeMap.SPACE_BELOW

  /** Space to the left (margin) paragraph attribute. */
  val SpaceLeft: jfxirm.StyleAttribute[JDouble] = jfxirm.StyleAttributeMap.SPACE_LEFT

  /** Space to the right (margin) paragraph attribute. */
  val SpaceRight: jfxirm.StyleAttribute[JDouble] = jfxirm.StyleAttributeMap.SPACE_RIGHT

  /** Strike-through style attribute. */
  val StrikeThrough: jfxirm.StyleAttribute[JBoolean] = jfxirm.StyleAttributeMap.STRIKE_THROUGH

  /**
   * Tab stops paragraph attribute.
   *
   * @since JavaFX 27 (incubator)
   */
  val TabStops: jfxirm.StyleAttribute[jfxirm.TabStops] = jfxirm.StyleAttributeMap.TAB_STOPS

  /** Text alignment paragraph attribute. */
  val TextAlignment: jfxirm.StyleAttribute[jfxst.TextAlignment] = jfxirm.StyleAttributeMap.TEXT_ALIGNMENT

  /** Text color attribute. */
  val TextColor: jfxirm.StyleAttribute[jfxsp.Color] = jfxirm.StyleAttributeMap.TEXT_COLOR

  /** Text highlight attribute 1, styled with CSS `.text-highlight-1`, since JavaFX 27. */
  val TextHighlight1: jfxirm.StyleAttribute[JBoolean] = jfxirm.StyleAttributeMap.TEXT_HIGHLIGHT_1

  /** Text highlight attribute 2, styled with CSS `.text-highlight-2`, since JavaFX 27. */
  val TextHighlight2: jfxirm.StyleAttribute[JBoolean] = jfxirm.StyleAttributeMap.TEXT_HIGHLIGHT_2

  /** Text highlight attribute 3, styled with CSS `.text-highlight-3`, since JavaFX 27. */
  val TextHighlight3: jfxirm.StyleAttribute[JBoolean] = jfxirm.StyleAttributeMap.TEXT_HIGHLIGHT_3

  /** Text highlight attribute 4, styled with CSS `.text-highlight-4`, since JavaFX 27. */
  val TextHighlight4: jfxirm.StyleAttribute[JBoolean] = jfxirm.StyleAttributeMap.TEXT_HIGHLIGHT_4

  /** Text highlight attribute 5, styled with CSS `.text-highlight-5`, since JavaFX 27. */
  val TextHighlight5: jfxirm.StyleAttribute[JBoolean] = jfxirm.StyleAttributeMap.TEXT_HIGHLIGHT_5

  /** Underline style attribute. */
  val Underline: jfxirm.StyleAttribute[JBoolean] = jfxirm.StyleAttributeMap.UNDERLINE

  /** Wavy underline attribute 1, styled with CSS `.wavy-underline-1`, since JavaFX 27. */
  val WavyUnderline1: jfxirm.StyleAttribute[JBoolean] = jfxirm.StyleAttributeMap.WAVY_UNDERLINE_1

  /** Wavy underline attribute 2, styled with CSS `.wavy-underline-2`, since JavaFX 27. */
  val WavyUnderline2: jfxirm.StyleAttribute[JBoolean] = jfxirm.StyleAttributeMap.WAVY_UNDERLINE_2

  /** Wavy underline attribute 3, styled with CSS `.wavy-underline-3`, since JavaFX 27. */
  val WavyUnderline3: jfxirm.StyleAttribute[JBoolean] = jfxirm.StyleAttributeMap.WAVY_UNDERLINE_3
}

/**
 * An immutable map of style attributes.
 * Use [[StyleAttributeMap.builder]] or [[StyleAttributeMap.of]] to create instances.
 *
 * Wraps [[https://openjfx.io/javadoc/27/jfx.incubator.richtext/jfx/incubator/scene/control/richtext/model/StyleAttributeMap.html jfx.incubator.scene.control.richtext.model.StyleAttributeMap]].
 *
 * @constructor Creates a new ScalaFX `StyleAttributeMap` wrapping a JavaFX `StyleAttributeMap`.
 * @param delegate JavaFX `StyleAttributeMap` to be wrapped.
 * @since JavaFX 24 (incubator)
 */
class StyleAttributeMap(override val delegate: jfxirm.StyleAttributeMap) extends SFXDelegate[jfxirm.StyleAttributeMap] {

  /** Returns `true` if this map contains no attributes. */
  def isEmpty: Boolean = delegate.isEmpty

  /**
   * Returns the attribute value, or `None` if no such attribute is present.
   *
   * @param attribute the attribute
   * @tparam V the attribute value type
   */
  def get[V](attribute: jfxirm.StyleAttribute[V]): Option[V] = Option(delegate.get(attribute))

  /**
   * Returns `true` if the attribute is present, even when its value is `null`.
   *
   * @param attribute the attribute
   */
  def contains(attribute: jfxirm.StyleAttribute[_]): Boolean = delegate.contains(attribute)

  /** The set of attributes present in this map. */
  def attributes: Set[StyleAttribute[_]] =
    delegate.getAttributes.asScala.map(a => new StyleAttribute(a): StyleAttribute[_]).toSet

  /**
   * Combines the attributes from this instance with the specified attributes, returning a new instance.
   *
   * @param attributes the attributes to combine with
   */
  def combine(attributes: StyleAttributeMap): StyleAttributeMap = new StyleAttributeMap(delegate.combine(attributes))

  /**
   * Returns `true` if the specified boolean attribute is present and set to `true`.
   *
   * @param attribute the boolean attribute
   */
  def getBoolean(attribute: jfxirm.StyleAttribute[JBoolean]): Boolean = delegate.getBoolean(attribute)

  /**
   * Returns the value of the numeric attribute, or `defaultValue` if the attribute is not present.
   *
   * @param attribute    the numeric attribute
   * @param defaultValue the default value
   */
  def getDouble(attribute: jfxirm.StyleAttribute[_ <: Number], defaultValue: Double): Double =
    delegate.getDouble(attribute, defaultValue)

  /** The paragraph background color, if set. */
  def background: Option[Color] = Option(delegate.getBackground).map(new Color(_))

  /** The bullet point, if set. */
  def bullet: Option[String] = Option(delegate.getBullet)

  /** The first line indent, if set. */
  def firstLineIndent: Option[Double] = Option(delegate.getFirstLineIndent).map(_.doubleValue)

  /** The font family, if set. */
  def fontFamily: Option[String] = Option(delegate.getFontFamily)

  /** The font size, if set. */
  def fontSize: Option[Double] = Option(delegate.getFontSize).map(_.doubleValue)

  /** The line spacing, if set. */
  def lineSpacing: Option[Double] = Option(delegate.getLineSpacing).map(_.doubleValue)

  /** The paragraph direction, if set. */
  def paragraphDirection: Option[ParagraphDirection] =
    Option(delegate.getParagraphDirection).map(ParagraphDirection.jfxEnum2sfx)

  /** The space above, if set. */
  def spaceAbove: Option[Double] = Option(delegate.getSpaceAbove).map(_.doubleValue)

  /** The space below, if set. */
  def spaceBelow: Option[Double] = Option(delegate.getSpaceBelow).map(_.doubleValue)

  /** The space to the left, if set. */
  def spaceLeft: Option[Double] = Option(delegate.getSpaceLeft).map(_.doubleValue)

  /** The space to the right, if set. */
  def spaceRight: Option[Double] = Option(delegate.getSpaceRight).map(_.doubleValue)

  /**
   * The tab stops, if set.
   *
   * @since JavaFX 27 (incubator)
   */
  def tabStops: Option[TabStops] = Option(delegate.getTabStops).map(new TabStops(_))

  /** The text alignment, if set. */
  def textAlignment: Option[TextAlignment] = Option(delegate.getTextAlignment).map(TextAlignment.jfxEnum2sfx)

  /** The text color, if set. */
  def textColor: Option[Color] = Option(delegate.getTextColor).map(new Color(_))

  /** Returns `true` if the bold attribute is present and is `true`. */
  def isBold: Boolean = delegate.isBold

  /** Returns `true` if the italic attribute is present and is `true`. */
  def isItalic: Boolean = delegate.isItalic

  /** Returns `true` if the strike-through attribute is present and is `true`. */
  def isStrikeThrough: Boolean = delegate.isStrikeThrough

  /** Returns `true` if the underline attribute is present and is `true`. */
  def isUnderline: Boolean = delegate.isUnderline
}
