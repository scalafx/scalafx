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
import scalafx.CoreIncludes.*
import scalafx.incubator.scene.control.richtext.model.*

import scala.language.implicitConversions

/**
 * Contains implicit methods to convert from JavaFX incubator classes in packages
 * `jfx.incubator.scene.control.richtext` and `jfx.incubator.scene.control.richtext.model`
 * to their ScalaFX counterparts.
 *
 * Importing `RichTextIncludes` is optional. The same conversions are defined in companion objects of the ScalaFX
 * classes, for instance [[scalafx.incubator.scene.control.richtext.TextPos.jfxTextPos2sfx]], so they are
 * found without an import. `RichTextIncludes` is not a part of `scalafx.Includes`.
 */
object RichTextIncludes extends RichTextIncludes

/**
 * Contains implicit methods to convert from JavaFX incubator classes in packages
 * `jfx.incubator.scene.control.richtext` and `jfx.incubator.scene.control.richtext.model`
 * to their ScalaFX counterparts.
 */
trait RichTextIncludes {

  /** Converts a JavaFX `CodeArea` instance to its ScalaFX counterpart. */
  implicit def jfxCodeArea2sfx(v: jfxir.CodeArea): CodeArea = CodeArea.jfxCodeArea2sfx(v)

  /** Converts a JavaFX `LineEnding` instance to its ScalaFX counterpart. */
  implicit def jfxLineEnding2sfx(v: jfxir.LineEnding): LineEnding = LineEnding.jfxLineEnding2sfx(v)

  /** Converts a JavaFX `LineNumberDecorator` instance to its ScalaFX counterpart. */
  implicit def jfxLineNumberDecorator2sfx(v: jfxir.LineNumberDecorator): LineNumberDecorator =
    LineNumberDecorator.jfxLineNumberDecorator2sfx(v)

  /** Converts a JavaFX `Marker` instance to its ScalaFX counterpart. */
  implicit def jfxMarker2sfx(v: jfxir.Marker): Marker = Marker.jfxMarker2sfx(v)

  /** Converts a JavaFX `RichTextArea` instance to its ScalaFX counterpart. */
  implicit def jfxRichTextArea2sfx(v: jfxir.RichTextArea): RichTextArea = RichTextArea.jfxRichTextArea2sfx(v)

  /** Converts a JavaFX `SelectionSegment` instance to its ScalaFX counterpart. */
  implicit def jfxSelectionSegment2sfx(v: jfxir.SelectionSegment): SelectionSegment =
    SelectionSegment.jfxSelectionSegment2sfx(v)

  /** Converts a JavaFX `SideDecorator` instance to its ScalaFX counterpart. */
  implicit def jfxSideDecorator2sfx(v: jfxir.SideDecorator): SideDecorator = SideDecorator.jfxSideDecorator2sfx(v)

  /** Converts a JavaFX `SyntaxDecorator` instance to its ScalaFX counterpart. */
  implicit def jfxSyntaxDecorator2sfx(v: jfxir.SyntaxDecorator): SyntaxDecorator =
    SyntaxDecorator.jfxSyntaxDecorator2sfx(v)

  /** Converts a JavaFX `TextPos` instance to its ScalaFX counterpart. */
  implicit def jfxTextPos2sfx(v: jfxir.TextPos): TextPos = TextPos.jfxTextPos2sfx(v)

  /** Converts a JavaFX `BasicTextModel` instance to its ScalaFX counterpart. */
  implicit def jfxBasicTextModel2sfx(v: jfxirm.BasicTextModel): BasicTextModel = BasicTextModel.jfxBasicTextModel2sfx(v)

  /** Converts a JavaFX `CodeTextModel` instance to its ScalaFX counterpart. */
  implicit def jfxCodeTextModel2sfx(v: jfxirm.CodeTextModel): CodeTextModel = CodeTextModel.jfxCodeTextModel2sfx(v)

  /** Converts a JavaFX `EmbeddedImage` instance to its ScalaFX counterpart. */
  implicit def jfxEmbeddedImage2sfx(v: jfxirm.EmbeddedImage): EmbeddedImage = EmbeddedImage.jfxEmbeddedImage2sfx(v)

  /** Converts a JavaFX `ParagraphDirection` instance to its ScalaFX counterpart. */
  implicit def jfxParagraphDirection2sfx(v: jfxirm.ParagraphDirection): ParagraphDirection =
    ParagraphDirection.jfxParagraphDirection2sfx(v)

  /** Converts a JavaFX `RichParagraph` instance to its ScalaFX counterpart. */
  implicit def jfxRichParagraph2sfx(v: jfxirm.RichParagraph): RichParagraph = RichParagraph.jfxRichParagraph2sfx(v)

  /** Converts a JavaFX `RichParagraph.Builder` instance to its ScalaFX counterpart. */
  implicit def jfxRichParagraphBuilder2sfx(v: jfxirm.RichParagraph.Builder): RichParagraph.Builder =
    RichParagraph.Builder.jfxRichParagraphBuilder2sfx(v)

  /** Converts a JavaFX `RichTextModel` instance to its ScalaFX counterpart. */
  implicit def jfxRichTextModel2sfx(v: jfxirm.RichTextModel): RichTextModel = RichTextModel.jfxRichTextModel2sfx(v)

  /** Converts a JavaFX `SimpleViewOnlyStyledModel` instance to its ScalaFX counterpart. */
  implicit def jfxSimpleViewOnlyStyledModel2sfx(v: jfxirm.SimpleViewOnlyStyledModel): SimpleViewOnlyStyledModel =
    SimpleViewOnlyStyledModel.jfxSimpleViewOnlyStyledModel2sfx(v)

  /** Converts a JavaFX `StyleAttributeMap` instance to its ScalaFX counterpart. */
  implicit def jfxStyleAttributeMap2sfx(v: jfxirm.StyleAttributeMap): StyleAttributeMap =
    StyleAttributeMap.jfxStyleAttributeMap2sfx(v)

  /** Converts a JavaFX `StyleAttributeMap.Builder` instance to its ScalaFX counterpart. */
  implicit def jfxStyleAttributeMapBuilder2sfx(v: jfxirm.StyleAttributeMap.Builder): StyleAttributeMap.Builder =
    StyleAttributeMap.Builder.jfxStyleAttributeMapBuilder2sfx(v)

  /** Converts a JavaFX `ContentChange` instance to its ScalaFX counterpart. */
  implicit def jfxContentChange2sfx(v: jfxirm.ContentChange): ContentChange = ContentChange.jfxContentChange2sfx(v)

  /** Converts a JavaFX `StyledInput` instance to its ScalaFX counterpart. */
  implicit def jfxStyledInput2sfx(v: jfxirm.StyledInput): StyledInput = StyledInput.jfxStyledInput2sfx(v)

  /** Converts a JavaFX `StyledSegment` instance to its ScalaFX counterpart. */
  implicit def jfxStyledSegment2sfx(v: jfxirm.StyledSegment): StyledSegment = StyledSegment.jfxStyledSegment2sfx(v)

  /** Converts a JavaFX `StyledSegment.Type` instance to its ScalaFX counterpart. */
  implicit def jfxStyledSegmentType2sfx(v: jfxirm.StyledSegment.Type): StyledSegment.Type =
    StyledSegment.Type.jfxStyledSegmentType2sfx(v)

  /** Converts a JavaFX `StyledTextModel` instance to its ScalaFX counterpart. */
  implicit def jfxStyledTextModel2sfx(v: jfxirm.StyledTextModel): StyledTextModel =
    StyledTextModel.jfxStyledTextModel2sfx(v)

  /** Converts a JavaFX `TabStops` instance to its ScalaFX counterpart. */
  implicit def jfxTabStops2sfx(v: jfxirm.TabStops): TabStops = TabStops.jfxTabStops2sfx(v)

  /** Converts a JavaFX `StyleAttribute` instance to its ScalaFX counterpart. */
  implicit def jfxStyleAttribute2sfx[T](v: jfxirm.StyleAttribute[T]): StyleAttribute[T] =
    StyleAttribute.jfxStyleAttribute2sfx(v)
}
