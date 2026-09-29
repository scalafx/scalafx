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

import jfx.incubator.scene.control.richtext as jfxir
import jfx.incubator.scene.control.richtext.skin as jfxirs
import org.scalatest.matchers.should.Matchers.*
import scalafx.incubator.scene.control.richtext.RichTextIncludes.*
import scalafx.incubator.scene.control.richtext.model.{RichTextModel, StyleAttributeMap, StyledInput}
import scalafx.testutil.{RunOnApplicationThread, SimpleSFXDelegateSpec}

class RichTextAreaSpec
    extends SimpleSFXDelegateSpec[jfxir.RichTextArea, RichTextArea](classOf[jfxir.RichTextArea], classOf[RichTextArea])
    with RunOnApplicationThread {

  override protected def getScalaClassInstance: RichTextArea = new RichTextArea(getJavaClassInstance)

  override protected def getJavaClassInstance: jfxir.RichTextArea = new jfxir.RichTextArea

  it should "append and style text" in {
    val textArea = new RichTextArea(new RichTextModel())
    textArea.appendText("Hello ", StyleAttributeMap.of(StyleAttributeMap.Bold, true))
    textArea.appendText("World!\nSecond")
    textArea.appendText(StyledInput.of(" paragraph"))

    textArea.paragraphCount should be(2)
    textArea.plainText(0) should be("Hello World!")
    textArea.plainText(1) should be("Second paragraph")
    textArea.styleAttributeMap(TextPos.ofLeading(0, 1), forInsert = false).isBold should be(true)
    textArea.styleAttributeMap(TextPos.ofLeading(0, 8), forInsert = false).isBold should be(false)

    textArea.applyStyle(
      TextPos.ofLeading(1, 0),
      textArea.paragraphEnd(1),
      StyleAttributeMap.of(StyleAttributeMap.Italic, true)
    )
    textArea.styleAttributeMap(TextPos.ofLeading(1, 2), forInsert = false).isItalic should be(true)
  }

  it should "track selection" in {
    val textArea = new RichTextArea()
    textArea.appendText("Hello World!")
    textArea.select(TextPos.Zero, TextPos.ofLeading(0, 5))

    textArea.hasNonEmptySelection should be(true)
    val selection: SelectionSegment = textArea.selection()
    selection.min should be(TextPos.Zero)
    selection.max.offset should be(5)
    textArea.anchorPosition().offset() should be(0)
    textArea.caretPosition().offset() should be(5)

    textArea.clearSelection()
    textArea.hasNonEmptySelection should be(false)
  }

  it should "support undo and redo" in {
    val textArea = new RichTextArea()
    // Editing functions, like undo, are provided by the skin
    textArea.delegate.setSkin(new jfxirs.RichTextAreaSkin(textArea))
    textArea.undoRedoEnabled should be(true)
    textArea.appendText("Hello")
    textArea.undoable() should be(true)
    // `undo()` does nothing when the caret position is `null`
    textArea.select(TextPos.Zero)
    textArea.undo()
    textArea.plainText(0) should be("")
    textArea.redoable() should be(true)
  }

  it should "set properties" in {
    val textArea = new RichTextArea {
      wrapText = true
      editable = false
      highlightCurrentParagraph = true
      leftDecorator = new LineNumberDecorator()
      insertStyles = StyleAttributeMap.of(StyleAttributeMap.Italic, true)
      lineEnding = LineEnding.CRLF
    }
    textArea.wrapText() should be(true)
    textArea.editable() should be(false)
    textArea.highlightCurrentParagraph() should be(true)
    textArea.leftDecorator() should not be null
    textArea.insertStyles().isItalic should be(true)
    textArea.lineEnding should be(LineEnding.CRLF)
  }
}
