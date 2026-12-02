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
import scalafx.CoreIncludes.*
import scalafx.delegate.{SFXDelegate, SFXEnumDelegate, SFXEnumDelegateCompanion}
import scalafx.scene.Node
import scalafx.scene.layout.Region
import scalafx.util.JavaConverters.*

import java.util.function.Supplier
import scala.language.implicitConversions

object StyledSegment {

  /** Converts JavaFX `StyledSegment` to ScalaFX, found without an import. `null` is converted to `null`. */
  implicit def jfxStyledSegment2sfx(v: jfxirm.StyledSegment): StyledSegment =
    if (v != null) new StyledSegment(v) else null

  implicit def sfxStyledSegment2jfx(v: StyledSegment): jfxirm.StyledSegment = if (v != null) v.delegate else null

  /** A styled segment that represents a line break. */
  val LineBreak: StyledSegment = new StyledSegment(jfxirm.StyledSegment.LINE_BREAK)

  /**
   * Creates a `StyledSegment` from a non-null plain text.
   * Important: text must not contain any characters < 0x20, except for TAB.
   *
   * @param text the segment text
   */
  def of(text: String): StyledSegment = new StyledSegment(jfxirm.StyledSegment.of(text))

  /**
   * Creates a `StyledSegment` from a non-null plain text and style attributes.
   * Important: text must not contain any characters < 0x20, except for TAB.
   *
   * @param text  the segment text
   * @param attrs the segment style attributes
   */
  def of(text: String, attrs: StyleAttributeMap): StyledSegment =
    new StyledSegment(jfxirm.StyledSegment.of(text, attrs))

  /**
   * Creates a `StyledSegment` that contains the document properties.
   *
   * @param props the document properties
   * @since JavaFX 27 (incubator)
   */
  def ofDocumentProperties(props: Map[String, String]): StyledSegment =
    new StyledSegment(jfxirm.StyledSegment.ofDocumentProperties(props.asJava))

  /**
   * Creates a `StyledSegment` that contains the document version.
   *
   * @param version the document version
   * @since JavaFX 27 (incubator)
   */
  def ofVersion(version: String): StyledSegment = new StyledSegment(jfxirm.StyledSegment.ofVersion(version))

  /**
   * Creates a `StyledSegment` which consists of a single inline node with the specified styles.
   *
   * {{{
   *   StyledSegment.ofInlineNode(() => new Button("OK"))
   * }}}
   *
   * @param generator the code to create a node instance, it is called each time the node is needed,
   *                  so it has to create a new node every time
   * @param attrs     the segment styles
   */
  def ofInlineNode(generator: () => Node, attrs: StyleAttributeMap = StyleAttributeMap.Empty): StyledSegment =
    new StyledSegment(jfxirm.StyledSegment.ofInlineNode(supplier(generator), attrs))

  /**
   * Creates a `StyledSegment` for a paragraph that contains a single region.
   *
   * {{{
   *   StyledSegment.ofRegion(() => new StackPane { children = Label("Region paragraph") })
   * }}}
   *
   * @param generator the code to create a region instance, it is called each time the region is needed,
   *                  so it has to create a new region every time
   */
  def ofRegion(generator: () => Region): StyledSegment =
    new StyledSegment(jfxirm.StyledSegment.ofRegion(supplier(generator)))

  /**
   * Creates a `StyledSegment` which contains paragraph attributes only.
   *
   * @param attrs the paragraph attributes
   */
  def ofParagraphAttributes(attrs: StyleAttributeMap): StyledSegment =
    new StyledSegment(jfxirm.StyledSegment.ofParagraphAttributes(attrs))

  /** JavaFX `Supplier` of the delegate of a ScalaFX node created by `generator`. */
  private[model] def supplier[J <: AnyRef](generator: () => SFXDelegate[J]): Supplier[J] = () => {
    val node = generator()
    if (node != null) node.delegate else null.asInstanceOf[J]
  }

  /**
   * Type of the styled segment.
   */
  object Type extends SFXEnumDelegateCompanion[jfxirm.StyledSegment.Type, Type] {

    /** Converts JavaFX `StyledSegment.Type` to ScalaFX, found without an import. `null` is converted to `null`. */
    implicit def jfxStyledSegmentType2sfx(v: jfxirm.StyledSegment.Type): Type =
      jfxEnum2sfx(v)

    /** Identifies a segment which contains the document properties. */
    case object DocumentProperties extends Type(jfxirm.StyledSegment.Type.DOCUMENT_PROPERTIES)

    /** Identifies a segment which contains an inline node. */
    case object InlineNode extends Type(jfxirm.StyledSegment.Type.INLINE_NODE)

    /** Identifies a line break segment. */
    case object LineBreak extends Type(jfxirm.StyledSegment.Type.LINE_BREAK)

    /** Identifies a segment which contains the paragraph attributes. */
    case object ParagraphAttributes extends Type(jfxirm.StyledSegment.Type.PARAGRAPH_ATTRIBUTES)

    /** Identifies a paragraph containing a single region. */
    case object Region extends Type(jfxirm.StyledSegment.Type.REGION)

    /** Identifies a text segment. */
    case object Text extends Type(jfxirm.StyledSegment.Type.TEXT)

    /** Identifies a segment which contains the document version. */
    case object Version extends Type(jfxirm.StyledSegment.Type.VERSION)

    /** Contain constants which will be the source for `values` List */
    override protected def unsortedValues: Array[Type] =
      Array(DocumentProperties, InlineNode, LineBreak, ParagraphAttributes, Region, Text, Version)
  }

  /**
   * Wraps [[https://openjfx.io/javadoc/27/jfx.incubator.richtext/jfx/incubator/scene/control/richtext/model/StyledSegment.Type.html jfx.incubator.scene.control.richtext.model.StyledSegment.Type]].
   */
  sealed abstract class Type(override val delegate: jfxirm.StyledSegment.Type)
      extends SFXEnumDelegate[jfxirm.StyledSegment.Type]
}

/**
 * Data structure used to modify the styled text model.
 * Each instance represents a single text segment with direct style and/or style names, a line break, an inline node,
 * a paragraph containing a single region, paragraph attributes, document properties, or document version.
 *
 * Wraps [[https://openjfx.io/javadoc/27/jfx.incubator.richtext/jfx/incubator/scene/control/richtext/model/StyledSegment.html jfx.incubator.scene.control.richtext.model.StyledSegment]].
 *
 * @constructor Creates a new ScalaFX `StyledSegment` wrapping a JavaFX `StyledSegment`.
 * @param delegate JavaFX `StyledSegment` to be wrapped.
 * @since JavaFX 24 (incubator)
 */
class StyledSegment(override val delegate: jfxirm.StyledSegment) extends SFXDelegate[jfxirm.StyledSegment] {

  /** The type of this segment. */
  def segmentType: StyledSegment.Type = StyledSegment.Type.jfxEnum2sfx(delegate.getType)

  /** The text associated with this segment, can be `null`. */
  def text: String = delegate.getText

  /** The length of text in the segment, or 0 for segments that contain no text. */
  def textLength: Int = delegate.getTextLength

  /** The code that creates an inline node, defined only for segments of `InlineNode` type. */
  def inlineNodeGenerator: Option[() => Node] =
    Option(delegate.getInlineNodeGenerator).map(g => () => jfxNode2sfx(g.get))

  /** The code that creates a paragraph region, defined only for segments of `Region` type. */
  def paragraphNodeGenerator: Option[() => Region] =
    Option(delegate.getParagraphNodeGenerator).map(g => () => jfxRegion2sfx(g.get))

  /**
   * Returns the style attributes of this segment, if any.
   *
   * @param resolver the style resolver to use, can be `null` if the segment does not use style names
   */
  def styleAttributeMap(resolver: jfxir.StyleResolver): Option[StyleAttributeMap] =
    Option(delegate.getStyleAttributeMap(resolver)).map(new StyleAttributeMap(_))

  /**
   * Creates a sub-segment of this segment.
   *
   * @param start the start offset
   * @param end   the end offset
   */
  def subSegment(start: Int, end: Int): StyledSegment = new StyledSegment(delegate.subSegment(start, end))

  /**
   * The document properties, or `None` if the segment type is not `DocumentProperties`.
   *
   * @since JavaFX 27 (incubator)
   */
  def documentProperties: Option[Map[String, String]] = Option(delegate.getDocumentProperties).map(_.asScala.toMap)

  /**
   * The document version, or `None` if the segment type is not `Version`.
   *
   * @since JavaFX 27 (incubator)
   */
  def version: Option[String] = Option(delegate.getVersion)
}
