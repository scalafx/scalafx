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

import jfx.incubator.scene.control.richtext as jfxir
import jfx.incubator.scene.control.richtext.model as jfxirm
import scalafx.CoreIncludes.*
import scalafx.beans.property.ReadOnlyBooleanProperty
import scalafx.delegate.SFXDelegate
import scalafx.event.subscriptions.Subscription
import scalafx.scene.input.DataFormat
import scalafx.incubator.scene.control.richtext.{LineEnding, Marker, TextPos}
import scalafx.util.JavaConverters.*

import scala.language.implicitConversions

object StyledTextModel {

  /** Converts JavaFX `StyledTextModel` to ScalaFX, found without an import. `null` is converted to `null`. */
  implicit def jfxStyledTextModel2sfx(v: jfxirm.StyledTextModel): StyledTextModel =
    if (v != null) new StyledTextModel(v) else null

  implicit def sfxStyledTextModel2jfx(v: StyledTextModel): jfxirm.StyledTextModel = if (v != null) v.delegate else null
}

/**
 * The base class for styled text models used by the `RichTextArea`.
 *
 * Wraps [[https://openjfx.io/javadoc/27/jfx.incubator.richtext/jfx/incubator/scene/control/richtext/model/StyledTextModel.html jfx.incubator.scene.control.richtext.model.StyledTextModel]].
 *
 * @constructor Creates a new ScalaFX `StyledTextModel` wrapping a JavaFX `StyledTextModel`.
 * @param delegate JavaFX `StyledTextModel` to be wrapped.
 * @since JavaFX 24 (incubator)
 */
class StyledTextModel(override val delegate: jfxirm.StyledTextModel) extends SFXDelegate[jfxirm.StyledTextModel] {

  /** Indicates whether the model supports content modifications. */
  def isWritable: Boolean = delegate.isWritable

  /** The number of paragraphs in the model. */
  def size: Int = delegate.size

  /**
   * Returns the plain text string for the specified paragraph.
   *
   * @param index the paragraph index in the range `0 until size`
   */
  def plainText(index: Int): String = delegate.getPlainText(index)

  /**
   * Returns a `RichParagraph` at the given model index.
   *
   * @param index the paragraph index in the range `0 until size`
   */
  def paragraph(index: Int): RichParagraph = new RichParagraph(delegate.getParagraph(index))

  /**
   * Returns the length of text in a paragraph at the specified index.
   *
   * @param index the paragraph index
   */
  def paragraphLength(index: Int): Int = delegate.getParagraphLength(index)

  /**
   * Returns the style attributes at the specified text position.
   *
   * @param resolver  the style resolver
   * @param pos       the text position
   * @param forInsert whether to pick preceding style at the segment boundary
   */
  def styleAttributeMap(resolver: jfxir.StyleResolver, pos: TextPos, forInsert: Boolean): StyleAttributeMap =
    new StyleAttributeMap(delegate.getStyleAttributeMap(resolver, pos, forInsert))

  /**
   * Adds a listener that will be notified about modifications of the model.
   *
   * {{{
   *   val subscription = model.onContentChange { change =>
   *     if (change.isEdit) println(s"Edited from \${change.start} to \${change.end}")
   *   }
   *   ...
   *   subscription.cancel()
   * }}}
   *
   * @param op code to execute when the model changes
   * @return subscription that can be used to remove the listener
   */
  def onContentChange(op: ContentChange => Unit): Subscription = {
    val listener = new jfxirm.StyledTextModel.Listener {
      override def onContentChange(ch: jfxirm.ContentChange): Unit = op(new ContentChange(ch))
    }
    delegate.addListener(listener)
    new Subscription {
      override def cancel(): Unit = delegate.removeListener(listener)
    }
  }

  /**
   * Returns the data formats supported by the model.
   *
   * @param forExport determines whether the operation is export (true) or import (false)
   */
  def supportedDataFormats(forExport: Boolean): Seq[DataFormat] =
    delegate.getSupportedDataFormats(forExport).asScala.map(new DataFormat(_)).toSeq

  /** The text position corresponding to the end of the document. */
  def documentEnd: TextPos = new TextPos(delegate.getDocumentEnd)

  /**
   * Returns a text position corresponding to the end of paragraph at the given index.
   *
   * @param index the paragraph index
   */
  def endOfParagraphTextPos(index: Int): TextPos = new TextPos(delegate.getEndOfParagraphTextPos(index))

  /**
   * Returns the text position guaranteed to be within the document and paragraph limits.
   *
   * @param p the text position, cannot be null
   */
  def clamp(p: TextPos): TextPos = new TextPos(delegate.clamp(p))

  /**
   * Returns a marker, which tracks the specified text position in the presence of edits.
   *
   * @param pos text position
   */
  def marker(pos: TextPos): Marker = new Marker(delegate.getMarker(pos))

  /**
   * Replaces the given range with the provided plain text.
   *
   * @param resolver the style resolver to use
   * @param start    start text position
   * @param end      end text position
   * @param text     text string to insert
   * @return the text position at the end of the inserted text, or `null` if the model is read only
   */
  def replace(resolver: jfxir.StyleResolver, start: TextPos, end: TextPos, text: String): TextPos =
    delegate.replace(resolver, start, end, text)

  /**
   * Replaces the given range with the provided styled text input.
   *
   * @param resolver the style resolver to use, can be null
   * @param start    start text position
   * @param end      end text position
   * @param input    the input content stream
   * @return the text position at the end of the inserted text, or `null` if the model is read only
   */
  def replace(resolver: jfxir.StyleResolver, start: TextPos, end: TextPos, input: StyledInput): TextPos =
    delegate.replace(resolver, start, end, input)

  /**
   * Applies the style attributes to the specified range in the document.
   *
   * @param start           the start of text range
   * @param end             the end of text range
   * @param attrs           the style attributes to set
   * @param mergeAttributes whether to merge or replace the attribute map
   */
  def applyStyle(start: TextPos, end: TextPos, attrs: StyleAttributeMap, mergeAttributes: Boolean): Unit =
    delegate.applyStyle(start, end, attrs, mergeAttributes)

  /** Indicates whether the undo/redo functionality is enabled. */
  def undoRedoEnabled: Boolean = delegate.isUndoRedoEnabled

  /** Enables or disables the undo/redo functionality. Disabling clears existing undo/redo entries. */
  def undoRedoEnabled_=(on: Boolean): Unit = delegate.setUndoRedoEnabled(on)

  /** Clears the undo-redo stack. */
  def clearUndoRedo(): Unit = delegate.clearUndoRedo()

  /** Indicates whether it is possible to undo the latest change. */
  def undoable: ReadOnlyBooleanProperty = delegate.undoableProperty

  /** Indicates whether it is possible to redo the latest undone change. */
  def redoable: ReadOnlyBooleanProperty = delegate.redoableProperty

  /**
   * The line ending characters used by the model.
   *
   * @since JavaFX 26 (incubator)
   */
  def lineEnding: LineEnding = LineEnding.jfxEnum2sfx(delegate.getLineEnding)

  /**
   * Sets the line ending characters used by the model.
   *
   * @param value the line ending, cannot be null
   * @since JavaFX 26 (incubator)
   */
  def lineEnding_=(value: LineEnding): Unit = delegate.setLineEnding(value)
}
