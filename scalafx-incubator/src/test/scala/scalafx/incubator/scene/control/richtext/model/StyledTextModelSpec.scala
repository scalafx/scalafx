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
import org.scalatest.matchers.should.Matchers.*
import scalafx.incubator.scene.control.richtext.TextPos
import scalafx.scene.input.DataFormat
import scalafx.testutil.{RunOnApplicationThread, SimpleSFXDelegateSpec}

class StyledTextModelSpec
    extends SimpleSFXDelegateSpec[jfxirm.StyledTextModel, StyledTextModel](
      classOf[jfxirm.StyledTextModel],
      classOf[StyledTextModel]
    )
    with RunOnApplicationThread {

  override protected def getScalaClassInstance: StyledTextModel = new StyledTextModel(getJavaClassInstance)

  override protected def getJavaClassInstance: jfxirm.StyledTextModel = new jfxirm.RichTextModel

  it should "notify about content changes with ScalaFX `ContentChange`" in {
    val model        = new RichTextModel()
    var changes      = List.empty[ContentChange]
    val subscription = model.onContentChange(change => changes = change :: changes)
    model.replace(null, TextPos.Zero, TextPos.Zero, "Hello\nWorld")
    changes should have size 1
    changes.head.isEdit should be(true)
    changes.head.start should be(TextPos.Zero)
    changes.head.linesAdded should be(1)
    model.applyStyle(TextPos.Zero, TextPos.ofLeading(0, 5), StyleAttributeMap.of(StyleAttributeMap.Bold, true), true)
    changes should have size 2
    changes.head.isEdit should be(false)
    subscription.cancel()
    model.replace(null, TextPos.Zero, TextPos.Zero, "!")
    changes should have size 2
  }

  it should "return supported data formats as ScalaFX `DataFormat`" in {
    val formats: Seq[DataFormat] = new RichTextModel().supportedDataFormats(true)
    formats should not be empty
    formats.map(_.delegate) should contain(javafx.scene.input.DataFormat.PLAIN_TEXT)
  }
}
