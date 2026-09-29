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
import scalafx.incubator.scene.control.richtext.RichTextIncludes.*
import scalafx.scene.paint.Color
import scalafx.testutil.{RunOnApplicationThread, SimpleSFXDelegateSpec}

class RichParagraphSpec
    extends SimpleSFXDelegateSpec[jfxirm.RichParagraph, RichParagraph](
      classOf[jfxirm.RichParagraph],
      classOf[RichParagraph]
    )
    with RunOnApplicationThread {

  override protected def getScalaClassInstance: RichParagraph = new RichParagraph(getJavaClassInstance)

  override protected def getJavaClassInstance: jfxirm.RichParagraph = jfxirm.RichParagraph.builder().build()

  it should "be created with a builder" in {
    val builder = RichParagraph.builder()
      .addSegment("val", StyleAttributeMap.of(StyleAttributeMap.Bold, true))
      .addSegment(" x = ")
      .addWithInlineStyle("1", "-fx-fill: blue;")
      .addHighlight(0, 3, Color.Yellow)
      .setParagraphAttributes(StyleAttributeMap.builder().setSpaceAbove(5).build())

    builder.segmentCount should be(3)
    builder.segment(0).text should be("val")

    val paragraph = builder.build()
    paragraph.plainText should be("val x = 1")
    paragraph.segmentCount should be(3)
    paragraph.segment(0).segmentType should be(StyledSegment.Type.Text)
    paragraph.paragraphAttributes.flatMap(_.spaceAbove) should be(Some(5.0))
  }
}
