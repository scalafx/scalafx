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
import scalafx.scene.control.{Button, Label}
import scalafx.scene.layout.StackPane
import scalafx.testutil.{CompareStaticMethodsByName, RunOnApplicationThread, SimpleSFXDelegateSpec}

class StyledSegmentSpec
    extends SimpleSFXDelegateSpec[jfxirm.StyledSegment, StyledSegment](
      classOf[jfxirm.StyledSegment],
      classOf[StyledSegment]
    )
    with RunOnApplicationThread
    with CompareStaticMethodsByName {

  override protected def getScalaClassInstance: StyledSegment = new StyledSegment(getJavaClassInstance)

  override protected def getJavaClassInstance: jfxirm.StyledSegment = jfxirm.StyledSegment.of("text")

  it should "create text segments with ScalaFX style attributes" in {
    val bold    = StyleAttributeMap.of(StyleAttributeMap.Bold, true)
    val segment = StyledSegment.of("Hello", bold)
    segment.segmentType should be(StyledSegment.Type.Text)
    segment.text should be("Hello")
    segment.textLength should be(5)
    segment.styleAttributeMap(null) should be(Some(bold))
    segment.inlineNodeGenerator should be(None)
    segment.paragraphNodeGenerator should be(None)
  }

  it should "return `None` for segments without style attributes" in {
    StyledSegment.LineBreak.styleAttributeMap(null) should be(None)
  }

  it should "create inline node segments from ScalaFX nodes" in {
    val segment = StyledSegment.ofInlineNode(() => new Button("OK"))
    segment.segmentType should be(StyledSegment.Type.InlineNode)
    val generator = segment.inlineNodeGenerator.get
    val node1     = generator()
    val node2     = generator()
    node1.delegate shouldBe a[javafx.scene.control.Button]
    node1.delegate should not be theSameInstanceAs(node2.delegate)
    segment.delegate.getInlineNodeGenerator.get shouldBe a[javafx.scene.control.Button]
  }

  it should "create inline node segments with style attributes" in {
    val italic  = StyleAttributeMap.of(StyleAttributeMap.Italic, true)
    val segment = StyledSegment.ofInlineNode(() => new Label("Hi"), italic)
    segment.styleAttributeMap(null) should be(Some(italic))
  }

  it should "create region segments from ScalaFX regions" in {
    val segment = StyledSegment.ofRegion(() => new StackPane { children = Label("Region") })
    segment.segmentType should be(StyledSegment.Type.Region)
    segment.paragraphNodeGenerator.map(_().delegate) match {
      case Some(region) => region shouldBe a[javafx.scene.layout.StackPane]
      case None         => fail("Region generator expected")
    }
  }

  it should "create paragraph attributes, document properties, and version segments" in {
    val alignment = StyleAttributeMap.of(StyleAttributeMap.TextAlignment, scalafx.scene.text.TextAlignment.Center)
    StyledSegment.ofParagraphAttributes(alignment).segmentType should be(StyledSegment.Type.ParagraphAttributes)
    val props = StyledSegment.ofDocumentProperties(Map("author" -> "ScalaFX"))
    props.segmentType should be(StyledSegment.Type.DocumentProperties)
    props.documentProperties should be(Some(Map("author" -> "ScalaFX")))
    StyledSegment.ofVersion("1.0").version should be(Some("1.0"))
    StyledSegment.of("text").version should be(None)
  }
}
