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
import org.scalatest.matchers.should.Matchers.*
import scalafx.incubator.scene.control.richtext.TextPos
import scalafx.testutil.{CompareStaticMethodsByName, SimpleSFXDelegateSpec}

class ContentChangeSpec
    extends SimpleSFXDelegateSpec[jfxirm.ContentChange, ContentChange](
      classOf[jfxirm.ContentChange],
      classOf[ContentChange]
    )
    with CompareStaticMethodsByName {

  // `ofEdit` and `ofStyleChange` take ScalaFX `TextPos`, not JavaFX `TextPos`.

  override protected def getScalaClassInstance: ContentChange = new ContentChange(getJavaClassInstance)

  override protected def getJavaClassInstance: jfxirm.ContentChange =
    jfxirm.ContentChange.ofStyleChange(jfxir.TextPos.ZERO, jfxir.TextPos.ZERO)

  it should "describe an edit" in {
    val end    = TextPos.ofLeading(1, 2)
    val change = ContentChange.ofEdit(TextPos.Zero, end, 3, 1, 2)
    change.isEdit should be(true)
    change.start should be(TextPos.Zero)
    change.end should be(end)
    change.charsAddedTop should be(3)
    change.linesAdded should be(1)
    change.charsAddedBottom should be(2)
  }

  it should "describe a style change" in {
    val change = ContentChange.ofStyleChange(TextPos.Zero, TextPos.ofLeading(0, 5))
    change.isEdit should be(false)
    change.end.offset should be(5)
    change.linesAdded should be(0)
  }
}
