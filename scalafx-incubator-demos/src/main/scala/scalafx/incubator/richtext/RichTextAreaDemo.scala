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

package scalafx.incubator.richtext

import scalafx.Includes.*
import scalafx.application.JFXApp3
import scalafx.application.JFXApp3.PrimaryStage
import scalafx.collections.ObservableBuffer
import scalafx.geometry.Insets
import scalafx.incubator.scene.control.richtext.RichTextIncludes.*
import scalafx.incubator.scene.control.richtext.model.StyleAttributeMap
import scalafx.incubator.scene.control.richtext.{LineNumberDecorator, RichTextArea, SelectionSegment, TextPos}
import scalafx.scene.Scene
import scalafx.scene.control.*
import scalafx.scene.layout.BorderPane
import scalafx.scene.paint.Color
import scalafx.scene.text.TextAlignment

/**
 * Demonstrates use of the `RichTextArea` (JavaFX incubator) as a simple rich text editor.
 *
 * Shows how to:
 *  - add styled text with `appendText` and `StyleAttributeMap`,
 *  - apply character and paragraph styles to the selection with `applyStyle`,
 *  - read styles at the caret with `activeStyleAttributeMap`,
 *  - track the caret position, and use undo/redo,
 *  - show line numbers with `LineNumberDecorator`.
 *
 * Note that `RichTextArea` is a JavaFX incubator feature, its API may change in future releases.
 */
object RichTextAreaDemo extends JFXApp3 {

  override def start(): Unit = {

    val textArea = new RichTextArea {
      wrapText = true
      contentPadding = Insets(10)
      highlightCurrentParagraph = true
    }

    // Initial content
    val heading = StyleAttributeMap.builder()
      .setBold(true)
      .setFontSize(22)
      .setTextColor(Color.DarkBlue)
      .setSpaceBelow(8)
      .build()
    textArea.appendText("ScalaFX RichTextArea\n", heading)
    textArea.appendText("Select some text and use the toolbar to change its style. Text can be ")
    textArea.appendText("bold", StyleAttributeMap.of(StyleAttributeMap.Bold, true))
    textArea.appendText(", ")
    textArea.appendText("italic", StyleAttributeMap.of(StyleAttributeMap.Italic, true))
    textArea.appendText(", ")
    textArea.appendText("underlined", StyleAttributeMap.of(StyleAttributeMap.Underline, true))
    textArea.appendText(", or ")
    textArea.appendText("colored", StyleAttributeMap.of(StyleAttributeMap.TextColor, Color.Crimson))
    textArea.appendText(".\n")
    textArea.appendText("Paragraphs can be aligned, for instance, this one is centered.\n")
    textArea.applyStyle(
      TextPos.ofLeading(2, 0),
      textArea.paragraphEnd(2),
      StyleAttributeMap.builder().setTextAlignment(TextAlignment.Center).build()
    )
    textArea.select(TextPos.Zero)
    textArea.clearUndoRedo()

    // Applies attributes to the selected text
    def applyToSelection(attrs: StyleAttributeMap): Unit = {
      val selection: SelectionSegment = textArea.selection()
      if (selection != null) {
        textArea.applyStyle(selection.min, selection.max, attrs)
      }
      textArea.requestFocus()
    }

    // Button toggling a boolean style, the new value is opposite to the style at the caret
    def toggleButton(label: String, buttonStyle: String, isSet: StyleAttributeMap => Boolean)(
      create: Boolean => StyleAttributeMap
    ): Button = new Button(label) {
      style = buttonStyle
      focusTraversable = false
      onAction = _ => applyToSelection(create(!isSet(textArea.activeStyleAttributeMap)))
    }

    val boldButton = toggleButton("B", "-fx-font-weight: bold;", _.isBold) { on =>
      StyleAttributeMap.of(StyleAttributeMap.Bold, on)
    }
    val italicButton = toggleButton("I", "-fx-font-style: italic;", _.isItalic) { on =>
      StyleAttributeMap.of(StyleAttributeMap.Italic, on)
    }
    val underlineButton = toggleButton("U", "-fx-underline: true;", _.isUnderline) { on =>
      StyleAttributeMap.of(StyleAttributeMap.Underline, on)
    }
    val strikeButton = toggleButton("S", "-fx-strikethrough: true;", _.isStrikeThrough) { on =>
      StyleAttributeMap.of(StyleAttributeMap.StrikeThrough, on)
    }

    val fontSizeChoice = new ComboBox[Double](Seq(10.0, 12.0, 14.0, 18.0, 22.0, 28.0, 36.0)) {
      tooltip = "Font size"
      value = 12.0
      focusTraversable = false
      onAction = _ => applyToSelection(StyleAttributeMap.of(StyleAttributeMap.FontSize, value()))
    }

    val colorPicker = new ColorPicker(Color.Black) {
      tooltip = "Text color"
      focusTraversable = false
      onAction = _ => applyToSelection(StyleAttributeMap.of(StyleAttributeMap.TextColor, value()))
    }

    val alignmentChoice = new ChoiceBox[TextAlignment](
      ObservableBuffer[TextAlignment](
        TextAlignment.Left,
        TextAlignment.Center,
        TextAlignment.Right,
        TextAlignment.Justify
      )
    ) {
      tooltip = "Paragraph alignment"
      value = TextAlignment.Left
      focusTraversable = false
      // Text alignment is a paragraph attribute, it is applied to whole paragraphs in the selection
      onAction = _ => applyToSelection(StyleAttributeMap.builder().setTextAlignment(value()).build())
    }

    val undoButton = new Button("Undo") {
      focusTraversable = false
      disable <== !textArea.undoable
      onAction = _ => textArea.undo()
    }
    val redoButton = new Button("Redo") {
      focusTraversable = false
      disable <== !textArea.redoable
      onAction = _ => textArea.redo()
    }

    val lineNumbersCheckBox = new CheckBox("Line numbers") {
      focusTraversable = false
      onAction = _ => textArea.leftDecorator = if (selected()) new LineNumberDecorator() else null
    }

    // Status bar shows the caret position
    val statusLabel = new Label()
    textArea.caretPosition.onChange { (_, _, pos) =>
      statusLabel.text = if (pos != null) s"Paragraph: ${pos.index + 1}, offset: ${pos.offset}" else ""
    }

    stage = new PrimaryStage {
      title = "RichTextArea Demo"
      scene = new Scene(720, 420) {
        root = new BorderPane {
          top = new ToolBar {
            items = Seq(
              boldButton,
              italicButton,
              underlineButton,
              strikeButton,
              new Separator(),
              fontSizeChoice,
              colorPicker,
              alignmentChoice,
              new Separator(),
              undoButton,
              redoButton,
              new Separator(),
              lineNumbersCheckBox
            )
          }
          center = textArea
          bottom = new ToolBar {
            items = Seq(statusLabel)
          }
        }
      }
    }

    textArea.requestFocus()
  }
}
