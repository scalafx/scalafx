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
import scalafx.scene.control.Button
import scalafx.scene.layout.Region
import scalafx.testutil.{RunOnApplicationThread, SimpleSFXDelegateSpec}

class SimpleViewOnlyStyledModelSpec
    extends SimpleSFXDelegateSpec[jfxirm.SimpleViewOnlyStyledModel, SimpleViewOnlyStyledModel](
      classOf[jfxirm.SimpleViewOnlyStyledModel],
      classOf[SimpleViewOnlyStyledModel]
    )
    with RunOnApplicationThread {

  override protected def getScalaClassInstance: SimpleViewOnlyStyledModel =
    new SimpleViewOnlyStyledModel(getJavaClassInstance)

  override protected def getJavaClassInstance: jfxirm.SimpleViewOnlyStyledModel = new jfxirm.SimpleViewOnlyStyledModel

  it should "add ScalaFX inline nodes and region paragraphs" in {
    val model = new SimpleViewOnlyStyledModel()
      .addSegment("Press ")
      .addNodeSegment(() => new Button("OK"))
      .nl()
      .addParagraph(() => new Region { prefHeight = 20 })
    // `nl()` leaves an empty paragraph, `addParagraph` appends the region paragraph after it
    model.size should be(3)
    model.paragraph(1).segmentCount should be(0)
    val inline = model.paragraph(0).segment(1)
    inline.segmentType should be(StyledSegment.Type.InlineNode)
    inline.inlineNodeGenerator.map(_().delegate).get shouldBe a[javafx.scene.control.Button]
    val region = model.paragraph(2).paragraphRegion.map(_().delegate).get
    region.getPrefHeight should be(20.0)
  }
}
