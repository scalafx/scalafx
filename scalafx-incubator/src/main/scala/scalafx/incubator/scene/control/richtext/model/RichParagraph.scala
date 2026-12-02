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

import jfx.incubator.scene.control.richtext.model as jfxirm
import scalafx.CoreIncludes.*
import scalafx.delegate.SFXDelegate
import scalafx.scene.layout.Region
import scalafx.scene.paint.Color
import scalafx.scene.Node

import scala.language.implicitConversions

object RichParagraph {

  /** Converts JavaFX `RichParagraph` to ScalaFX, found without an import. `null` is converted to `null`. */
  implicit def jfxRichParagraph2sfx(v: jfxirm.RichParagraph): RichParagraph =
    if (v != null) new RichParagraph(v) else null

  implicit def sfxRichParagraph2jfx(v: RichParagraph): jfxirm.RichParagraph = if (v != null) v.delegate else null

  /**
   * Creates a paragraph consisting of a single region.
   *
   * {{{
   *   RichParagraph.of(() => new StackPane { children = Label("Region paragraph") })
   * }}}
   *
   * @param paragraphGenerator the content generator, it is called each time the region is needed,
   *                           so it has to create a new region every time
   */
  def of(paragraphGenerator: () => Region): RichParagraph =
    new RichParagraph(jfxirm.RichParagraph.of(StyledSegment.supplier(paragraphGenerator)))

  /**
   * Creates a new builder for immutable `RichParagraph`s.
   *
   * {{{
   *   val paragraph = RichParagraph.builder()
   *     .addSegment("val", StyleAttributeMap.of(StyleAttributeMap.Bold, true))
   *     .addSegment(" x = 1")
   *     .build()
   * }}}
   */
  def builder(): Builder = new Builder(jfxirm.RichParagraph.builder())

  object Builder {

    /** Converts JavaFX `RichParagraph.Builder` to ScalaFX, found without an import. `null` is converted to `null`. */
    implicit def jfxRichParagraphBuilder2sfx(v: jfxirm.RichParagraph.Builder): Builder =
      if (v != null) new Builder(v) else null

    implicit def sfxBuilder2jfx(v: Builder): jfxirm.RichParagraph.Builder = if (v != null) v.delegate else null
  }

  /**
   * Builder for immutable [[RichParagraph]]s.
   *
   * Wraps [[https://openjfx.io/javadoc/27/jfx.incubator.richtext/jfx/incubator/scene/control/richtext/model/RichParagraph.Builder.html jfx.incubator.scene.control.richtext.model.RichParagraph.Builder]].
   *
   * @constructor Creates a new ScalaFX `Builder` wrapping a JavaFX `Builder`.
   * @param delegate JavaFX `Builder` to be wrapped.
   */
  class Builder(override val delegate: jfxirm.RichParagraph.Builder) extends SFXDelegate[jfxirm.RichParagraph.Builder] {

    /**
     * Adds a text segment with no styling.
     *
     * @param text the text to append, must not contain `\n`
     */
    def addSegment(text: String): Builder = { delegate.addSegment(text); this }

    /**
     * Adds a styled text segment.
     *
     * @param text  the text to append, must not contain `\n`
     * @param attrs the style attributes, cannot be null
     */
    def addSegment(text: String, attrs: StyleAttributeMap): Builder = { delegate.addSegment(text, attrs); this }

    /**
     * Adds a styled text segment made of a part of the source string.
     *
     * @param text  the source string
     * @param start the start offset of the input string
     * @param end   the end offset of the input string
     * @param attrs the style attributes
     */
    def addSegment(text: String, start: Int, end: Int, attrs: StyleAttributeMap): Builder = {
      delegate.addSegment(text, start, end, attrs); this
    }

    /**
     * Appends a text segment styled with the stylesheet style names.
     *
     * @param text the text string
     * @param css  the style names
     */
    def addWithStyleNames(text: String, css: String*): Builder = { delegate.addWithStyleNames(text, css: _*); this }

    /**
     * Appends a text segment styled with both the inline style and the stylesheet style names.
     *
     * @param text  the text string
     * @param style the inline style, for instance, `"-fx-fill:red;"`
     * @param css   the style names
     */
    def addWithInlineAndStyleNames(text: String, style: String, css: String*): Builder = {
      delegate.addWithInlineAndStyleNames(text, style, css: _*); this
    }

    /**
     * Appends a text segment styled with the inline style.
     *
     * @param text  the text string
     * @param style the inline style, for instance, `"-fx-fill:red;"`
     */
    def addWithInlineStyle(text: String, style: String): Builder = { delegate.addWithInlineStyle(text, style); this }

    /**
     * Adds a color background highlight. Use translucent colors to enable multiple highlights.
     *
     * @param start  the start offset
     * @param length the length of the highlight
     * @param color  the background color
     */
    def addHighlight(start: Int, length: Int, color: Color): Builder = {
      delegate.addHighlight(start, length, color); this
    }

    /**
     * Adds a highlight with the specified style names.
     *
     * @param start  the start offset
     * @param length the length of the highlight
     * @param css    the style names
     */
    def addHighlight(start: Int, length: Int, css: String*): Builder = {
      delegate.addHighlight(start, length, css: _*); this
    }

    /**
     * Adds a wavy underline, typically used as a spell checker indicator, with the given color.
     *
     * @param start  the start offset
     * @param length the length of the underline
     * @param color  the underline color
     */
    def addWavyUnderline(start: Int, length: Int, color: Color): Builder = {
      delegate.addWavyUnderline(start, length, color); this
    }

    /**
     * Adds a wavy underline, typically used as a spell checker indicator, with the specified style names.
     *
     * @param start  the start offset
     * @param length the length of the underline
     * @param css    the style names
     */
    def addWavyUnderline(start: Int, length: Int, css: String*): Builder = {
      delegate.addWavyUnderline(start, length, css: _*); this
    }

    /**
     * Adds an inline node with the specified styles.
     *
     * {{{
     *   RichParagraph.builder().addSegment("Press ").addInlineNode(() => new Button("OK")).build()
     * }}}
     *
     * @param generator the code creating the node, it is called each time the node is needed,
     *                  so it has to create a new node every time
     * @param attrs     the segment styles
     */
    def addInlineNode(generator: () => Node, attrs: StyleAttributeMap = StyleAttributeMap.Empty): Builder = {
      delegate.addInlineNode(StyledSegment.supplier(generator), attrs); this
    }

    /**
     * Sets the paragraph attributes.
     *
     * @param attrs the paragraph attributes
     */
    def setParagraphAttributes(attrs: StyleAttributeMap): Builder = { delegate.setParagraphAttributes(attrs); this }

    /** The number of segments currently added to the builder. */
    def segmentCount: Int = delegate.getSegmentCount

    /**
     * Returns the segment at the specified index.
     *
     * @param index the segment index
     */
    def segment(index: Int): StyledSegment = new StyledSegment(delegate.getSegment(index))

    /** Creates an instance of immutable `RichParagraph` from information in this builder. */
    def build(): RichParagraph = new RichParagraph(delegate.build())
  }
}

/**
 * Represents a single immutable paragraph within the styled text model.
 * Use [[RichParagraph.builder]] to create instances.
 *
 * Wraps [[https://openjfx.io/javadoc/27/jfx.incubator.richtext/jfx/incubator/scene/control/richtext/model/RichParagraph.html jfx.incubator.scene.control.richtext.model.RichParagraph]].
 *
 * @constructor Creates a new ScalaFX `RichParagraph` wrapping a JavaFX `RichParagraph`.
 * @param delegate JavaFX `RichParagraph` to be wrapped.
 * @since JavaFX 24 (incubator)
 */
class RichParagraph(override val delegate: jfxirm.RichParagraph) extends SFXDelegate[jfxirm.RichParagraph] {

  /** The generator of the paragraph region, defined when the paragraph is represented by a single region. */
  def paragraphRegion: Option[() => Region] =
    Option(delegate.getParagraphRegion).map(g => () => jfxRegion2sfx(g.get))

  /** The plain text of this paragraph, or `null`. */
  def plainText: String = delegate.getPlainText

  /** The number of segments in the paragraph. */
  def segmentCount: Int = delegate.getSegmentCount

  /**
   * Returns the segment at the specified index.
   *
   * @param index the segment index
   */
  def segment(index: Int): StyledSegment = new StyledSegment(delegate.getSegment(index))

  /** The paragraph attributes, if any. */
  def paragraphAttributes: Option[StyleAttributeMap] =
    Option(delegate.getParagraphAttributes).map(new StyleAttributeMap(_))
}
