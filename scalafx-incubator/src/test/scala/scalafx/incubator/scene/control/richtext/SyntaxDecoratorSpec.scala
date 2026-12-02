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
import org.scalatest.matchers.should.Matchers.*
import scalafx.incubator.scene.control.richtext.model.{CodeTextModel, RichParagraph, StyleAttributeMap}
import scalafx.testutil.{RunOnApplicationThread, SimpleSFXDelegateSpec}

class SyntaxDecoratorSpec
    extends SimpleSFXDelegateSpec[jfxir.SyntaxDecorator, SyntaxDecorator](
      classOf[jfxir.SyntaxDecorator],
      classOf[SyntaxDecorator]
    )
    with RunOnApplicationThread {

  override protected def getScalaClassInstance: SyntaxDecorator = new SyntaxDecorator(getJavaClassInstance)

  override protected def getJavaClassInstance: jfxir.SyntaxDecorator =
    SyntaxDecorator((model, index) => RichParagraph.builder().addSegment(model.plainText(index)).build()).delegate

  it should "decorate CodeTextModel paragraphs" in {
    val bold      = StyleAttributeMap.of(StyleAttributeMap.Bold, true)
    var changes   = List.empty[SyntaxDecorator.Change]
    val decorator = SyntaxDecorator(
      (model, index) => RichParagraph.builder().addSegment(model.plainText(index), bold).build(),
      change => changes = change :: changes
    )

    val model = new CodeTextModel()
    model.decorator = decorator
    model.insertText(TextPos.Zero, "val x = 1")

    val paragraph = model.paragraph(0)
    paragraph.plainText should be("val x = 1")
    paragraph.segment(0).styleAttributeMap(null).exists(_.isBold) should be(true)
    changes should not be empty
    val change = changes.head
    change.model.delegate should be theSameInstanceAs model.delegate
    change.start should be(TextPos.Zero)
    change.charsTop should be(9)
    change.linesAdded should be(0)
  }
}
