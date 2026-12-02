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
import scalafx.testutil.{CompareStaticMethodsByName, RunOnApplicationThread, SimpleSFXDelegateSpec}

class StyledInputSpec
    extends SimpleSFXDelegateSpec[jfxirm.StyledInput, StyledInput](classOf[jfxirm.StyledInput], classOf[StyledInput])
    with RunOnApplicationThread
    with CompareStaticMethodsByName {

  // `StyledInput.of` takes a ScalaFX `StyleAttributeMap`, not a JavaFX one.

  override protected def getScalaClassInstance: StyledInput = new StyledInput(getJavaClassInstance)

  override protected def getJavaClassInstance: jfxirm.StyledInput = jfxirm.StyledInput.of("text")

  it should "create input with ScalaFX style attributes" in {
    val bold  = StyleAttributeMap.of(StyleAttributeMap.Bold, true)
    val input = StyledInput.of("Hello", bold)
    val model = new RichTextModel()
    model.replace(null, model.documentEnd, model.documentEnd, input)
    model.plainText(0) should be("Hello")
    model.paragraph(0).segment(0).styleAttributeMap(null) should be(Some(bold))
  }
}
