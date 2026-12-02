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

import java.io.InputStream
import scala.language.implicitConversions

object SimpleViewOnlyStyledModel {

  /** Converts JavaFX `SimpleViewOnlyStyledModel` to ScalaFX, found without an import. `null` is converted to `null`. */
  implicit def jfxSimpleViewOnlyStyledModel2sfx(v: jfxirm.SimpleViewOnlyStyledModel): SimpleViewOnlyStyledModel =
    if (v != null) new SimpleViewOnlyStyledModel(v) else null

  implicit def sfxSimpleViewOnlyStyledModel2jfx(v: SimpleViewOnlyStyledModel): jfxirm.SimpleViewOnlyStyledModel =
    if (v != null) v.delegate else null

  /**
   * Creates the model from the supplied text string by breaking it down into individual text segments,
   * by splitting on newline characters.
   *
   * @param text the input multi-line text
   */
  def of(text: String): SimpleViewOnlyStyledModel =
    new SimpleViewOnlyStyledModel(jfxirm.SimpleViewOnlyStyledModel.of(text))
}

/**
 * A simple, view-only, in-memory, styled text model. The content is created by appending segments
 * to the last paragraph, and starting new paragraphs with `nl()`.
 *
 * {{{
 *   val model = new SimpleViewOnlyStyledModel()
 *     .addSegment("Hello ", StyleAttributeMap.of(StyleAttributeMap.Bold, true))
 *     .addSegment("World!")
 *     .nl()
 *     .addSegment("Second paragraph")
 * }}}
 *
 * Wraps [[https://openjfx.io/javadoc/27/jfx.incubator.richtext/jfx/incubator/scene/control/richtext/model/SimpleViewOnlyStyledModel.html jfx.incubator.scene.control.richtext.model.SimpleViewOnlyStyledModel]].
 *
 * @constructor Creates a new ScalaFX `SimpleViewOnlyStyledModel` wrapping a JavaFX `SimpleViewOnlyStyledModel`.
 * @param delegate JavaFX `SimpleViewOnlyStyledModel` to be wrapped. By default, an empty model.
 * @since JavaFX 24 (incubator)
 */
class SimpleViewOnlyStyledModel(
  override val delegate: jfxirm.SimpleViewOnlyStyledModel = new jfxirm.SimpleViewOnlyStyledModel
) extends StyledTextModel(delegate)
    with SFXDelegate[jfxirm.SimpleViewOnlyStyledModel] {

  /**
   * Appends a text segment to the last paragraph.
   *
   * @param text the text to append, must not contain newline symbols
   */
  def addSegment(text: String): SimpleViewOnlyStyledModel = { delegate.addSegment(text); this }

  /**
   * Appends a text segment styled with the specified style attributes.
   *
   * @param text  the text to append, must not contain control symbols other than TAB
   * @param attrs the style attributes
   */
  def addSegment(text: String, attrs: StyleAttributeMap): SimpleViewOnlyStyledModel = {
    delegate.addSegment(text, attrs); this
  }

  /**
   * Appends a text segment styled with both the inline style and the stylesheet style names.
   *
   * @param text  the text to append, must not contain `\n`
   * @param style the inline style, for instance, `"-fx-fill:red;"`
   * @param css   the stylesheet style names
   */
  def addWithInlineAndStyleNames(text: String, style: String, css: String*): SimpleViewOnlyStyledModel = {
    delegate.addWithInlineAndStyleNames(text, style, css: _*); this
  }

  /**
   * Appends a text segment styled with the stylesheet style names.
   *
   * @param text the text to append, must not contain `\n`
   * @param css  the stylesheet style names
   */
  def addWithStyleNames(text: String, css: String*): SimpleViewOnlyStyledModel = {
    delegate.addWithStyleNames(text, css: _*); this
  }

  /**
   * Appends a text segment styled with the inline style.
   *
   * @param text  the text to append, must not contain `\n`
   * @param style the inline style, for instance, `"-fx-fill:red;"`
   */
  def addWithInlineStyle(text: String, style: String): SimpleViewOnlyStyledModel = {
    delegate.addWithInlineStyle(text, style); this
  }

  /**
   * Adds a highlight of the given color to the specified range within the last paragraph.
   *
   * @param start  the start offset
   * @param length the length of the highlight
   * @param color  the highlight color
   */
  def highlight(start: Int, length: Int, color: Color): SimpleViewOnlyStyledModel = {
    delegate.highlight(start, length, color); this
  }

  /**
   * Adds a highlight with the specified style names to the specified range within the last paragraph.
   *
   * @param start  the start offset
   * @param length the length of the highlight
   * @param css    the highlight style names
   */
  def highlight(start: Int, length: Int, css: String*): SimpleViewOnlyStyledModel = {
    delegate.highlight(start, length, css: _*); this
  }

  /**
   * Adds a wavy underline, typically used as a spell checker indicator, to the specified range within the last paragraph.
   *
   * @param start  the start offset
   * @param length the length of the underline
   * @param color  the underline color
   */
  def addWavyUnderline(start: Int, length: Int, color: Color): SimpleViewOnlyStyledModel = {
    delegate.addWavyUnderline(start, length, color); this
  }

  /**
   * Adds a wavy underline with the specified style names to the specified range within the last paragraph.
   *
   * @param start  the start offset
   * @param length the length of the underline
   * @param css    the underline style names
   */
  def addWavyUnderline(start: Int, length: Int, css: String*): SimpleViewOnlyStyledModel = {
    delegate.addWavyUnderline(start, length, css: _*); this
  }

  /**
   * Adds a paragraph containing an image. This method does not close the input stream.
   *
   * @param in the input stream providing the image
   */
  def addImage(in: InputStream): SimpleViewOnlyStyledModel = { delegate.addImage(in); this }

  /**
   * Adds a paragraph containing a region.
   *
   * @param generator the code creating the paragraph content, it is called each time the region is needed,
   *                  so it has to create a new region every time
   */
  def addParagraph(generator: () => Region): SimpleViewOnlyStyledModel = {
    delegate.addParagraph(StyledSegment.supplier(generator)); this
  }

  /**
   * Adds an inline node to the last paragraph.
   *
   * @param generator the code creating the embedded node, it is called each time the node is needed,
   *                  so it has to create a new node every time
   */
  def addNodeSegment(generator: () => Node): SimpleViewOnlyStyledModel = {
    delegate.addNodeSegment(StyledSegment.supplier(generator)); this
  }

  /** Adds a new paragraph, as if inserting a newline symbol into the text. */
  def nl(): SimpleViewOnlyStyledModel = { delegate.nl(); this }

  /**
   * Adds `count` new paragraphs, as if inserting a newline symbol into the text `count` times.
   *
   * @param count the number of paragraphs to append
   */
  def nl(count: Int): SimpleViewOnlyStyledModel = { delegate.nl(count); this }

  /**
   * Sets the last paragraph's attributes.
   *
   * @param attrs the paragraph attributes
   */
  def setParagraphAttributes(attrs: StyleAttributeMap): SimpleViewOnlyStyledModel = {
    delegate.setParagraphAttributes(attrs); this
  }
}
