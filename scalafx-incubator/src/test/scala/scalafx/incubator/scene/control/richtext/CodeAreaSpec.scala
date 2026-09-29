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
import jfx.incubator.scene.control.richtext.model as jfxirm
import org.scalatest.matchers.should.Matchers.*
import scalafx.incubator.scene.control.richtext.RichTextIncludes.*
import scalafx.incubator.scene.control.richtext.model.{CodeTextModel, RichParagraph, StyleAttributeMap}
import scalafx.scene.text.Font
import scalafx.testutil.{RunOnApplicationThread, SimpleSFXDelegateSpec}

class CodeAreaSpec
    extends SimpleSFXDelegateSpec[jfxir.CodeArea, CodeArea](classOf[jfxir.CodeArea], classOf[CodeArea])
    with RunOnApplicationThread {

  override protected def getScalaClassInstance: CodeArea = new CodeArea(getJavaClassInstance)

  override protected def getJavaClassInstance: jfxir.CodeArea = new jfxir.CodeArea

  it should "set text and properties" in {
    val codeArea = new CodeArea(new CodeTextModel()) {
      lineNumbersEnabled = true
      tabSize = 4
      lineSpacing = 2
      font = Font.font("Monospaced", 14)
    }
    codeArea.text = "val x = 1\nval y = 2"

    codeArea.text should be("val x = 1\nval y = 2")
    codeArea.paragraphCount should be(2)
    codeArea.lineNumbersEnabled() should be(true)
    codeArea.tabSize() should be(4)
    codeArea.lineSpacing() should be(2.0)
    codeArea.font().getSize should be(14.0)
  }

  it should "use syntax decorator" in {
    val keyword  = StyleAttributeMap.of(StyleAttributeMap.Bold, true)
    val codeArea = new CodeArea {
      syntaxDecorator = SyntaxDecorator { (model, index) =>
        val text    = model.plainText(index)
        val builder = RichParagraph.builder()
        if (text.startsWith("val")) builder.addSegment("val", keyword).addSegment(text.substring(3))
        else builder.addSegment(text)
        builder.build()
      }
    }
    codeArea.text = "val x = 1"

    codeArea.syntaxDecorator should not be null
    // Decorator styles are in paragraphs created by the model
    val paragraph = new CodeTextModel(codeArea.model().asInstanceOf[jfxirm.CodeTextModel]).paragraph(0)
    paragraph.segmentCount should be(2)
    paragraph.segment(0).text should be("val")
    paragraph.segment(0).styleAttributeMap(null).isBold should be(true)
    paragraph.segment(1).styleAttributeMap(null).isBold should be(false)
  }
}
