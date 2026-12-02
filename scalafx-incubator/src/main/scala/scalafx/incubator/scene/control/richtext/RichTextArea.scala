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

package scalafx.incubator.scene.control.richtext

import javafx.beans.property as jfxbp
import javafx.scene.input as jfxsi
import javafx.{css as jfxcss, geometry as jfxg, util as jfxu}
import jfx.incubator.scene.control.input as jfxii
import jfx.incubator.scene.control.richtext as jfxir
import jfx.incubator.scene.control.richtext.model as jfxirm
import scalafx.CoreIncludes.*
import scalafx.beans.property.{BooleanProperty, ObjectProperty, ReadOnlyBooleanProperty, ReadOnlyObjectProperty}
import scalafx.delegate.SFXDelegate
import scalafx.geometry.Insets
import scalafx.incubator.scene.control.richtext.model.{StyleAttributeMap, StyledInput, StyledTextModel}
import scalafx.scene.control.Control
import scalafx.scene.input.DataFormat
import scalafx.util.Duration
import scalafx.util.JavaConverters.*

import java.io.{InputStream, OutputStream}
import scala.collection.mutable
import scala.language.implicitConversions

object RichTextArea {

  /** Converts JavaFX `RichTextArea` to ScalaFX, found without an import. `null` is converted to `null`. */
  implicit def jfxRichTextArea2sfx(v: jfxir.RichTextArea): RichTextArea =
    if (v != null) new RichTextArea(v) else null

  implicit def sfxRichTextArea2jfx(v: RichTextArea): jfxir.RichTextArea = if (v != null) v.delegate else null

  /** The CSS metadata associated with this class. */
  def classCssMetaData: mutable.Buffer[jfxcss.CssMetaData[_ <: jfxcss.Styleable, _]] =
    jfxir.RichTextArea.getClassCssMetaData.asScala

  /**
   * Adapts JavaFX `ReadOnlyProperty`, used by `RichTextArea` API, to a ScalaFX `ReadOnlyObjectProperty`.
   */
  private[richtext] def toReadOnlyObjectProperty[T](p: jfxbp.ReadOnlyProperty[T]): ReadOnlyObjectProperty[T] =
    p match {
      case null                                           => null
      case op: jfxbp.ReadOnlyObjectProperty[T @unchecked] => new ReadOnlyObjectProperty[T](op)
      case _                                              =>
        val wrapper = new jfxbp.ReadOnlyObjectWrapper[T](p.getBean, p.getName)
        wrapper.bind(p)
        new ReadOnlyObjectProperty[T](wrapper.getReadOnlyProperty)
    }
}

/**
 * The `RichTextArea` control is designed for visualizing and editing rich text that can be styled in a variety of ways.
 *
 * The text is stored in a model, by default in an editable [[scalafx.incubator.scene.control.richtext.model.RichTextModel RichTextModel]].
 * Text styles are specified using [[scalafx.incubator.scene.control.richtext.model.StyleAttributeMap StyleAttributeMap]].
 *
 * {{{
 *   val textArea = new RichTextArea {
 *     wrapText = true
 *   }
 *   textArea.appendText("Hello ", StyleAttributeMap.of(StyleAttributeMap.Bold, true))
 *   textArea.appendText("World!\n")
 * }}}
 *
 * Wraps [[https://openjfx.io/javadoc/27/jfx.incubator.richtext/jfx/incubator/scene/control/richtext/RichTextArea.html jfx.incubator.scene.control.richtext.RichTextArea]].
 *
 * Note that the `RichTextArea` is an incubator feature of JavaFX. Its API may change in future releases.
 *
 * @constructor Creates a new ScalaFX `RichTextArea` wrapping a JavaFX `RichTextArea`.
 * @param delegate JavaFX `RichTextArea` to be wrapped. By default, an instance with an editable `RichTextModel`.
 * @since JavaFX 24 (incubator)
 */
class RichTextArea(override val delegate: jfxir.RichTextArea = new jfxir.RichTextArea)
    extends Control(delegate)
    with SFXDelegate[jfxir.RichTextArea] {

  /**
   * Creates an instance using the specified model. Multiple `RichTextArea` instances can work off a single model.
   *
   * @param model the model
   */
  def this(model: StyledTextModel) = this(new jfxir.RichTextArea(model))

  // Properties

  /**
   * Tracks the selection anchor position within the document. The value can be `null`.
   * This read-only property is derived from the `selection` property.
   */
  def anchorPosition: ReadOnlyObjectProperty[jfxir.TextPos] =
    RichTextArea.toReadOnlyObjectProperty(delegate.anchorPositionProperty)

  /**
   * Tracks the caret position within the document. The value can be `null`.
   * This read-only property is derived from the `selection` property.
   */
  def caretPosition: ReadOnlyObjectProperty[jfxir.TextPos] =
    RichTextArea.toReadOnlyObjectProperty(delegate.caretPositionProperty)

  /**
   * Tracks the current selection. The value can be `null`.
   */
  def selection: ReadOnlyObjectProperty[jfxir.SelectionSegment] =
    RichTextArea.toReadOnlyObjectProperty(delegate.selectionProperty)

  /**
   * Indicates the target text position during drag-and-drop operations.
   */
  def dropTarget: ReadOnlyObjectProperty[jfxir.TextPos] =
    RichTextArea.toReadOnlyObjectProperty(delegate.dropTargetProperty)

  /**
   * Determines the caret blink period. This property cannot be set to `null`.
   * Can be styled with CSS using `-fx-caret-blink-period` name. Default value is 1000 ms.
   */
  def caretBlinkPeriod: ObjectProperty[jfxu.Duration] = delegate.caretBlinkPeriodProperty

  def caretBlinkPeriod_=(v: Duration): Unit = {
    caretBlinkPeriod() = v
  }

  /**
   * Specifies the padding for the `RichTextArea` content. The value can be `null`, which is treated as no padding.
   * Can be styled with CSS using `-fx-content-padding` name.
   */
  def contentPadding: ObjectProperty[jfxg.Insets] = delegate.contentPaddingProperty

  def contentPadding_=(v: Insets): Unit = {
    contentPadding() = v
  }

  /**
   * Controls whether caret will be displayed or not.
   * Can be styled with CSS using `-fx-display-caret` name. Default value is `true`.
   */
  def displayCaret: BooleanProperty = delegate.displayCaretProperty

  def displayCaret_=(v: Boolean): Unit = {
    displayCaret() = v
  }

  /**
   * Indicates whether this `RichTextArea` can be edited by the user, provided the model is also writable.
   * Default value is `true`.
   */
  def editable: BooleanProperty = delegate.editableProperty

  def editable_=(v: Boolean): Unit = {
    editable() = v
  }

  /**
   * Indicates whether the current paragraph will be visually highlighted.
   * Can be styled with CSS using `-fx-highlight-current-paragraph` name. Default value is `false`.
   */
  def highlightCurrentParagraph: BooleanProperty = delegate.highlightCurrentParagraphProperty

  def highlightCurrentParagraph_=(v: Boolean): Unit = {
    highlightCurrentParagraph() = v
  }

  /**
   * Specifies the styles to be in effect for the characters to be inserted via user input.
   * The value can be `null`, in which case the styles are determined by the model.
   */
  def insertStyles: ObjectProperty[jfxirm.StyleAttributeMap] = delegate.insertStylesProperty

  def insertStyles_=(v: StyleAttributeMap): Unit = {
    insertStyles() = v
  }

  /**
   * Specifies the left-side paragraph decorator, for instance, a [[LineNumberDecorator]]. The value can be `null`.
   */
  def leftDecorator: ObjectProperty[jfxir.SideDecorator] = delegate.leftDecoratorProperty

  def leftDecorator_=(v: SideDecorator): Unit = {
    leftDecorator() = v
  }

  /**
   * Specifies the right-side paragraph decorator. The value can be `null`.
   */
  def rightDecorator: ObjectProperty[jfxir.SideDecorator] = delegate.rightDecoratorProperty

  def rightDecorator_=(v: SideDecorator): Unit = {
    rightDecorator() = v
  }

  /**
   * Determines the `StyledTextModel` to use with this `RichTextArea`.
   * The model can be `null`, which results in an empty, uneditable control.
   */
  def model: ObjectProperty[jfxirm.StyledTextModel] = delegate.modelProperty

  def model_=(v: StyledTextModel): Unit = {
    model() = v
  }

  /** Indicates whether it is possible to redo the latest undone change. */
  def redoable: ReadOnlyBooleanProperty = delegate.redoableProperty

  /** Indicates whether it is possible to undo the latest change. */
  def undoable: ReadOnlyBooleanProperty = delegate.undoableProperty

  /**
   * Determines whether the preferred height is the same as the content height.
   * When set to `true`, the vertical scroll bar is disabled.
   * Can be styled with CSS using `-fx-use-content-height` name. Default value is `false`.
   */
  def useContentHeight: BooleanProperty = delegate.useContentHeightProperty

  def useContentHeight_=(v: Boolean): Unit = {
    useContentHeight() = v
  }

  /**
   * Determines whether the preferred width is the same as the content width.
   * When set to `true`, the horizontal scroll bar is disabled.
   * Can be styled with CSS using `-fx-use-content-width` name. Default value is `false`.
   */
  def useContentWidth: BooleanProperty = delegate.useContentWidthProperty

  def useContentWidth_=(v: Boolean): Unit = {
    useContentWidth() = v
  }

  /**
   * Indicates whether text should be wrapped. Setting this property to `true` hides the horizontal scroll bar.
   * Can be styled with CSS using `-fx-wrap-text` name. Default value is `false`.
   */
  def wrapText: BooleanProperty = delegate.wrapTextProperty

  def wrapText_=(v: Boolean): Unit = {
    wrapText() = v
  }

  /** The bounds of the document area in local coordinates, determined by the skin. The value may be `null`. */
  def documentArea: ReadOnlyObjectProperty[jfxg.Bounds] = delegate.documentAreaProperty

  // Model related settings

  /**
   * The model's line ending characters. Returns `LineEnding.system()` if the model is `null`.
   *
   * @since JavaFX 26 (incubator)
   */
  def lineEnding: LineEnding = delegate.getLineEnding

  /**
   * Sets the model's line ending characters. Does nothing if the model is `null`.
   *
   * @since JavaFX 26 (incubator)
   */
  def lineEnding_=(v: LineEnding): Unit = delegate.setLineEnding(v)

  /**
   * Indicates whether undo/redo functionality is enabled in the model. Returns `false` if the model is `null`.
   *
   * @since JavaFX 26 (incubator)
   */
  def undoRedoEnabled: Boolean = delegate.isUndoRedoEnabled

  /**
   * Controls whether undo/redo functionality is enabled in the model.
   * Setting the value to `false` clears existing undo/redo entries. Does nothing if the model is `null`.
   *
   * @since JavaFX 26 (incubator)
   */
  def undoRedoEnabled_=(v: Boolean): Unit = delegate.setUndoRedoEnabled(v)

  // Text and style

  /**
   * Appends the styled text to the end of the document.
   * Any embedded `"\n"` or `"\r\n"` sequences result in a new paragraph being added.
   *
   * @param text  the text to append
   * @param attrs the style attributes
   * @return the text position at the end of the appended text, or `null` if editing is disabled
   */
  def appendText(text: String, attrs: StyleAttributeMap): TextPos = delegate.appendText(text, attrs)

  /**
   * Appends the text to the end of the document.
   * Any embedded `"\n"` or `"\r\n"` sequences result in a new paragraph being added.
   *
   * @param text the text to append
   * @return the text position at the end of the appended text, or `null` if editing is disabled
   */
  def appendText(text: String): TextPos = delegate.appendText(text)

  /**
   * Appends the styled content to the end of the document.
   *
   * @param in the input stream
   * @return the text position at the end of the appended text, or `null` if editing is disabled
   */
  def appendText(in: StyledInput): TextPos = delegate.appendText(in)

  /**
   * Inserts the styled text at the specified position.
   *
   * @param pos   the insert position
   * @param text  the text to insert
   * @param attrs the style attributes
   * @return the text position at the end of the inserted text, or `null` if editing is disabled
   */
  def insertText(pos: TextPos, text: String, attrs: StyleAttributeMap): TextPos = delegate.insertText(pos, text, attrs)

  /**
   * Inserts the styled content at the specified position.
   *
   * @param pos the insert position
   * @param in  the input stream
   * @return the text position at the end of the inserted text, or `null` if editing is disabled
   */
  def insertText(pos: TextPos, in: StyledInput): TextPos = delegate.insertText(pos, in)

  /**
   * Replaces the specified range with the new text.
   *
   * @param start the start text position
   * @param end   the end text position
   * @param text  the input text
   * @return the new caret position at the end of inserted text, or `null` if the change cannot be made
   */
  def replaceText(start: TextPos, end: TextPos, text: String): TextPos = delegate.replaceText(start, end, text)

  /**
   * Replaces the specified range with the new input.
   *
   * @param start the start text position
   * @param end   the end text position
   * @param in    the input stream
   * @return the new caret position at the end of inserted text, or `null` if the change cannot be made
   */
  def replaceText(start: TextPos, end: TextPos, in: StyledInput): TextPos = delegate.replaceText(start, end, in)

  /**
   * Applies the specified style to the selected range. The specified attributes will be merged,
   * overriding the existing ones. When applying paragraph attributes, the affected range might extend beyond
   * `start` and `end` to include whole paragraphs.
   *
   * @param start the start of text range
   * @param end   the end of text range
   * @param attrs the style attributes to apply
   */
  def applyStyle(start: TextPos, end: TextPos, attrs: StyleAttributeMap): Unit = delegate.applyStyle(start, end, attrs)

  /**
   * Sets the specified style to the selected range. All the existing attributes in the selected range
   * will be cleared.
   *
   * @param start the start of text range
   * @param end   the end of text range
   * @param attrs the style attributes to set
   */
  def setStyle(start: TextPos, end: TextPos, attrs: StyleAttributeMap): Unit = delegate.setStyle(start, end, attrs)

  /**
   * Returns style attributes which contain character and paragraph attributes.
   * When selection exists, returns the attributes at the first selected character.
   * When no selection exists, returns the attributes at the character which immediately precedes the caret.
   */
  def activeStyleAttributeMap: StyleAttributeMap = delegate.getActiveStyleAttributeMap

  /**
   * Returns the style attributes of the character at the specified position.
   *
   * @param pos       the text position
   * @param forInsert whether to pick preceding style at the segment boundary
   */
  def styleAttributeMap(pos: TextPos, forInsert: Boolean): StyleAttributeMap =
    delegate.getStyleAttributeMap(pos, forInsert)

  /** Returns the number of paragraphs in the model. */
  def paragraphCount: Int = delegate.getParagraphCount

  /**
   * Returns the plain text at the specified paragraph index.
   *
   * @param index the paragraph index, `0 until paragraphCount`
   */
  def plainText(index: Int): String = delegate.getPlainText(index)

  /** Returns the text position corresponding to the end of the document. */
  def documentEnd: TextPos = delegate.getDocumentEnd

  /**
   * Returns the text position corresponding to the end of paragraph.
   *
   * @param index paragraph index
   */
  def paragraphEnd(index: Int): TextPos = delegate.getParagraphEnd(index)

  /**
   * Determines the text position at the specified screen coordinates, or `null`.
   *
   * @param screenX the screen x coordinate
   * @param screenY the screen y coordinate
   */
  def textPosition(screenX: Double, screenY: Double): TextPos = delegate.getTextPosition(screenX, screenY)

  // Selection

  /**
   * Moves both the caret and the anchor to the specified position, clearing any existing selection.
   *
   * @param pos the text position
   */
  def select(pos: TextPos): Unit = delegate.select(pos)

  /**
   * Selects the specified range and places the caret at the new position.
   *
   * @param anchor the new selection anchor position
   * @param caret  the new caret position
   */
  def select(anchor: TextPos, caret: TextPos): Unit = delegate.select(anchor, caret)

  /**
   * Extends selection to the specified position.
   *
   * @param pos the text position
   */
  def extendSelection(pos: TextPos): Unit = delegate.extendSelection(pos)

  /** Clears existing selection, if any. */
  def clearSelection(): Unit = delegate.clearSelection()

  /** Returns `true` when a non-empty selection exists. */
  def hasNonEmptySelection: Boolean = delegate.hasNonEmptySelection

  // Drag and drop

  /**
   * Attempts to set the drop target position at the specified screen coordinates.
   *
   * @param screenX the screen x coordinate
   * @param screenY the screen y coordinate
   */
  def setDropTarget(screenX: Double, screenY: Double): Unit = delegate.setDropTarget(screenX, screenY)

  /**
   * Sets the value of the `dropTarget` property to `null`.
   *
   * @since JavaFX 27 (incubator)
   */
  def clearDropTarget(): Unit = delegate.clearDropTarget()

  // Clipboard and I/O

  /**
   * Copies the selected text in the specified format to the clipboard.
   *
   * @param format the data format to use
   */
  def copy(format: DataFormat): Unit = delegate.copy(format)

  /**
   * Pastes the clipboard content at the caret, or, if selection exists, replacing the selected text.
   *
   * @param format the data format to use
   */
  def paste(format: DataFormat): Unit = delegate.paste(format)

  /**
   * Replaces the current document with the content read from the stream using the specified data format.
   * This method does not close the input stream.
   *
   * @param format the data format
   * @param in     the input stream
   */
  def read(format: DataFormat, in: InputStream): Unit = delegate.read(format, in)

  /**
   * Replaces the current document with the content read from the stream.
   * The model picks the best data format to use. This method does not close the input stream.
   *
   * @param in the input stream
   */
  def read(in: InputStream): Unit = delegate.read(in)

  /**
   * Writes the current document to the output stream using the specified data format.
   * This method does not close the output stream.
   *
   * @param format the data format
   * @param out    the output stream
   */
  def write(format: DataFormat, out: OutputStream): Unit = delegate.write(format, out)

  /**
   * Writes the current document to the output stream using the highest priority data format.
   * This method does not close the output stream.
   *
   * @param out the output stream
   */
  def write(out: OutputStream): Unit = delegate.write(out)

  // Undo/redo, document

  /** Clears the document. */
  def clear(): Unit = delegate.clear()

  /** Clears the undo-redo stack of the underlying model. */
  def clearUndoRedo(): Unit = delegate.clearUndoRedo()

  /** Provides audio and/or visual error feedback. The default implementation does nothing. */
  def errorFeedback(): Unit = delegate.errorFeedback()

  // Advanced API, returns JavaFX objects

  /**
   * The input map, which allows customizing key bindings and function handlers.
   * Note that the input map is not wrapped by ScalaFX yet, it is a JavaFX object.
   */
  def inputMap: jfxii.InputMap = delegate.getInputMap

  /**
   * Executes a function mapped to the specified function tag, see `jfx.incubator.scene.control.richtext.RichTextArea.Tag`.
   *
   * @param tag the function tag
   */
  def execute(tag: jfxii.FunctionTag): Unit = delegate.execute(tag)

  /**
   * Executes the default function mapped to the specified function tag.
   *
   * @param tag the function tag
   */
  def executeDefault(tag: jfxii.FunctionTag): Unit = delegate.executeDefault(tag)

  /**
   * The style handler registry for this control, intended for use by the skin subclasses.
   * Note that the registry is not wrapped by ScalaFX yet, it is a JavaFX object.
   */
  def styleHandlerRegistry: jfxir.StyleHandlerRegistry = delegate.getStyleHandlerRegistry

  // Editing and navigation, can be remapped via `inputMap`

  /** When selection exists, deletes selected text. Otherwise, deletes the character preceding the caret, possibly breaking up the grapheme clusters. This method does nothing if the control is not editable or the model is not writable, or the model or the caret position is `null`. */
  def backspace(): Unit = delegate.backspace()

  /** When selection exists, copies the selected rich text to the clipboard in all the formats supported by the model. This method does nothing if the model or the caret position is `null`. */
  def copy(): Unit = delegate.copy()

  /** Transfers the currently selected text to the clipboard, removing the current selection. This method does nothing if the control is not editable or the model is not writable, or the model or the caret position is `null`. */
  def cut(): Unit = delegate.cut()

  /** When selection exists, deletes selected text. Otherwise, deletes the symbol at the caret. When the symbol at the caret is a grapheme cluster, deletes the whole cluster. This method does nothing if the control is not editable or the model is not writable, or the model or the caret position is `null`. */
  def delete(): Unit = delegate.delete()

  /** When selection exists, deletes selected paragraphs. Otherwise, deletes the paragraph at the caret. This method does nothing if the control is not editable or the model is not writable, or the model or the caret position is `null`. */
  def deleteParagraph(): Unit = delegate.deleteParagraph()

  /** Deletes text from the caret position to the start of the paragraph, ignoring existing selection. This method does nothing if the control is not editable or the model is not writable, or the model or the caret position is `null`. */
  def deleteParagraphStart(): Unit = delegate.deleteParagraphStart()

  /** Deletes from the caret position to the end of next word, ignoring existing selection. When the caret is in an empty paragraph, deletes the paragraph. This method does nothing if the control is not editable or the model is not writable, or the model or the caret position is `null`. */
  def deleteWordNextEnd(): Unit = delegate.deleteWordNextEnd()

  /** Deletes from the caret position to the start of next word, ignoring existing selection. When the caret is in an empty paragraph, deletes the paragraph. This method does nothing if the control is not editable or the model is not writable, or the model or the caret position is `null`. */
  def deleteWordNextStart(): Unit = delegate.deleteWordNextStart()

  /** Deletes (multiple) empty paragraphs or text from the caret position to the start of the previous word, ignoring existing selection. This method does nothing if the control is not editable or the model is not writable, or the model or the caret position is `null`. */
  def deleteWordPrevious(): Unit = delegate.deleteWordPrevious()

  /** Clears the selected text range by moving anchor to the caret position. */
  def deselect(): Unit = delegate.deselect()

  /** Inserts a line break at the caret. If selection exists, first deletes the selected text. This method does nothing if the control is not editable or the model is not writable, or the model or the caret position is `null`. */
  def insertLineBreak(): Unit = delegate.insertLineBreak()

  /** Inserts a tab symbol at the caret. If selection exists, first deletes the selected text. This method does nothing if the control is not editable or the model is not writable, or the model or the caret position is `null`. */
  def insertTab(): Unit = delegate.insertTab()

  /** Moves the caret to after the last character of the text, clearing an existing selection. */
  def moveDocumentEnd(): Unit = delegate.moveDocumentEnd()

  /** Moves the caret to before the first character of the text, clearing an existing selection. */
  def moveDocumentStart(): Unit = delegate.moveDocumentStart()

  /** Moves the caret one visual line down, clearing an existing selection. This method does nothing when the caret position is `null`. */
  def moveDown(): Unit = delegate.moveDown()

  /** Moves the caret left, clearing an existing selection range. This method does nothing when the caret position is `null`. */
  def moveLeft(): Unit = delegate.moveLeft()

  /** Moves the caret to the end of the visual text line at caret, clearing an existing selection. This method does nothing when the caret position is `null`. */
  def moveLineEnd(): Unit = delegate.moveLineEnd()

  /** Moves the caret to the start of the visual text line at caret, clearing an existing selection. This method does nothing when the caret position is `null`. */
  def moveLineStart(): Unit = delegate.moveLineStart()

  /** Moves the caret to the end of the current paragraph, or, if already there, to the end of the next paragraph. This method does nothing when the caret position is `null`. */
  def moveParagraphDown(): Unit = delegate.moveParagraphDown()

  /** Moves the caret to the end of the paragraph at caret, clearing an existing selection. This method does nothing when the caret position is `null`. */
  def moveParagraphEnd(): Unit = delegate.moveParagraphEnd()

  /** Moves the caret to the start of the current paragraph, clearing an existing selection. This method does nothing when the caret position is `null`. */
  def moveParagraphStart(): Unit = delegate.moveParagraphStart()

  /** Moves the caret to the start of the current paragraph, or, if already there, to the start of the previous paragraph. This method does nothing when the caret position is `null`. */
  def moveParagraphUp(): Unit = delegate.moveParagraphUp()

  /** Moves the caret to the next symbol, clearing an existing selection. This method does nothing when the caret position is `null`. */
  def moveRight(): Unit = delegate.moveRight()

  /** Moves the caret one visual line up, clearing an existing selection. This method does nothing when the caret position is `null`. */
  def moveUp(): Unit = delegate.moveUp()

  /** Moves the caret to the beginning of previous word in a left-to-right setting (or the beginning of the next word in a right-to-left setting), clearing an existing selection. This method does nothing when the caret position is `null`. */
  def moveWordLeft(): Unit = delegate.moveWordLeft()

  /** Moves the caret to the end of the next word, clearing an existing selection. This method does nothing when the caret position is `null`. */
  def moveWordNextEnd(): Unit = delegate.moveWordNextEnd()

  /** Moves the caret to the start of next word, clearing an existing selection. This method does nothing when the caret position is `null`. */
  def moveWordNextStart(): Unit = delegate.moveWordNextStart()

  /** Moves the caret to the beginning of previous word, clearing an existing selection. This method does nothing when the caret position is `null`. */
  def moveWordPrevious(): Unit = delegate.moveWordPrevious()

  /** Moves the caret to the beginning of next word in a left-to-right setting (or the beginning of the previous word in a right-to-left setting), clearing an existing selection. This method does nothing when the caret position is `null`. */
  def moveWordRight(): Unit = delegate.moveWordRight()

  /** Move caret one visual page down, clearing an existing selection. This method does nothing when the caret position is `null`. */
  def pageDown(): Unit = delegate.pageDown()

  /** Move caret one visual page up, clearing an existing selection. This method does nothing when the caret position is `null`. */
  def pageUp(): Unit = delegate.pageUp()

  /** Pastes the clipboard content at the caret, or, if selection exists, replacing the selected text. This method clears the selection afterward. It is up to the model to pick the best data format to paste. This method does nothing if the control is not editable or the model is not writable, or the model or the caret position is `null`. */
  def paste(): Unit = delegate.paste()

  /** Pastes the plain text clipboard content at the caret, or, if selection exists, replacing the selected text. This method does nothing if the control is not editable or the model is not writable, or the model or the caret position is `null`. */
  def pastePlainText(): Unit = delegate.pastePlainText()

  /** If possible, redoes the last undone modification. If `redoable` returns false, then calling this method has no effect. */
  def redo(): Unit = delegate.redo()

  /** Selects all the text in the document: the anchor is set at the document start, while the caret is positioned at the end of the document. */
  def selectAll(): Unit = delegate.selectAll()

  /** Extends selection one visual text line down. This method does nothing when the caret position is `null`. */
  def selectDown(): Unit = delegate.selectDown()

  /** Extends selection one symbol to the left. This method does nothing when the caret position is `null`. */
  def selectLeft(): Unit = delegate.selectLeft()

  /** Extends selection one visible page down. This method does nothing when the caret position is `null`. */
  def selectPageDown(): Unit = delegate.selectPageDown()

  /** Extends selection one visible page up. This method does nothing when the caret position is `null`. */
  def selectPageUp(): Unit = delegate.selectPageUp()

  /** Selects the current paragraph. This method does nothing when the caret position is `null`. */
  def selectParagraph(): Unit = delegate.selectParagraph()

  /** Extends selection to the end of the current paragraph, or, if already at the end, to the end of the next paragraph. This method does nothing when the caret position is `null`. */
  def selectParagraphDown(): Unit = delegate.selectParagraphDown()

  /** Selects from the current position to the paragraph end. This method does nothing when the caret position is `null`. */
  def selectParagraphEnd(): Unit = delegate.selectParagraphEnd()

  /** Selects from the current position to the paragraph start. This method does nothing when the caret position is `null`. */
  def selectParagraphStart(): Unit = delegate.selectParagraphStart()

  /** Extends selection to the start of the current paragraph, or, if already at the start, to the start of the previous paragraph. This method does nothing when the caret position is `null`. */
  def selectParagraphUp(): Unit = delegate.selectParagraphUp()

  /** Extends selection one symbol (or grapheme cluster) to the right. This method does nothing when the caret position is `null`. */
  def selectRight(): Unit = delegate.selectRight()

  /** Extends selection to the end of the document. This method does nothing when the caret position is `null`. */
  def selectToDocumentEnd(): Unit = delegate.selectToDocumentEnd()

  /** Extends selection to the start of the document. */
  def selectToDocumentStart(): Unit = delegate.selectToDocumentStart()

  /** Extends selection to the end of the visual text line at caret. This method does nothing when the caret position is `null`. */
  def selectToLineEnd(): Unit = delegate.selectToLineEnd()

  /** Extends selection to the start of the visual text line at caret. */
  def selectToLineStart(): Unit = delegate.selectToLineStart()

  /** Extends selection one visual text line up. This method does nothing when the caret position is `null`. */
  def selectUp(): Unit = delegate.selectUp()

  /** Selects a word at the caret position. This method does nothing when the caret position is `null`. */
  def selectWord(): Unit = delegate.selectWord()

  /** Moves the caret to the beginning of previous word in a left-to-right setting, or to the beginning of the next word in a right-to-left setting. This does not cause the selection to be cleared. Rather, the anchor stays put and the caretPosition is moved to the beginning of next word. This method does nothing when the caret position is `null`. */
  def selectWordLeft(): Unit = delegate.selectWordLeft()

  /** Extends selection to the end of the next word. This method does nothing when the caret position is `null`. */
  def selectWordNextEnd(): Unit = delegate.selectWordNextEnd()

  /** Moves the caret to the start of the next word. This does not cause the selection to be cleared. Rather, the anchor stays put and the caretPosition is moved to the beginning of next word. This method does nothing when the caret position is `null`. */
  def selectWordNextStart(): Unit = delegate.selectWordNextStart()

  /** Moves the caret to the beginning of previous word. This does not cause the selection to be cleared. Rather, the anchor stays put and the caretPosition is moved to the beginning of previous word. This method does nothing when the caret position is `null`. */
  def selectWordPrevious(): Unit = delegate.selectWordPrevious()

  /** Moves the caret to the beginning of next word in a left-to-right setting, or to the beginning of the previous word in a right-to-left setting. This does not cause the selection to be cleared. Rather, the anchor stays put and the caretPosition is moved to the beginning of next word. This method does nothing when the caret position is `null`. */
  def selectWordRight(): Unit = delegate.selectWordRight()

  /** If possible, undoes the last modification. If `undoable` returns false, then calling this method has no effect. This method does nothing if the control is not editable or the model is not writable, or the model or the caret position is `null`. */
  def undo(): Unit = delegate.undo()
}
