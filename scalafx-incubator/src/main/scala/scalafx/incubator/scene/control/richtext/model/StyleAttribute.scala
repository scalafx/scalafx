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
import scalafx.CoreIncludes.*
import scalafx.delegate.SFXDelegate

import scala.language.implicitConversions

object StyleAttribute {
  implicit def sfxStyleAttribute2jfx[T](v: StyleAttribute[T]): jfxirm.StyleAttribute[T] =
    if (v != null) v.delegate else null

  /**
   * Creates a character attribute.
   *
   * @param name the attribute name
   * @param type the attribute value type
   * @tparam P the attribute value type
   * @return the new character attribute instance
   */
  def character[P](name: String, `type`: Class[P]): StyleAttribute[P] =
    new StyleAttribute(jfxirm.StyleAttribute.character(name, `type`))

  /**
   * Creates a document attribute.
   *
   * @param name the attribute name
   * @param type the attribute value type
   * @tparam P the attribute value type
   * @return the new document attribute instance
   * @since JavaFX 27 (incubator)
   */
  def document[P](name: String, `type`: Class[P]): StyleAttribute[P] =
    new StyleAttribute(jfxirm.StyleAttribute.document(name, `type`))

  /**
   * Creates an inline node character attribute.
   *
   * @param name the attribute name
   * @param type the attribute value type
   * @tparam P the attribute value type
   * @return the new attribute instance
   * @since JavaFX 27 (incubator)
   */
  def inlineNode[P](name: String, `type`: Class[P]): StyleAttribute[P] =
    new StyleAttribute(jfxirm.StyleAttribute.inlineNode(name, `type`))

  /**
   * Creates a paragraph attribute.
   *
   * @param name the attribute name
   * @param type the attribute value type
   * @tparam P the attribute value type
   * @return the new paragraph attribute instance
   * @since JavaFX 27 (incubator)
   */
  def paragraph[P](name: String, `type`: Class[P]): StyleAttribute[P] =
    new StyleAttribute(jfxirm.StyleAttribute.paragraph(name, `type`))
}

/**
 * Style attribute provides a way to specify style in the `RichTextArea`.
 * Standard attributes are defined in [[StyleAttributeMap$ StyleAttributeMap]], for instance, `StyleAttributeMap.Bold`.
 *
 * Wraps [[https://openjfx.io/javadoc/27/jfx.incubator.richtext/jfx/incubator/scene/control/richtext/model/StyleAttribute.html jfx.incubator.scene.control.richtext.model.StyleAttribute]].
 *
 * @constructor Creates a new ScalaFX `StyleAttribute` wrapping a JavaFX `StyleAttribute`.
 * @param delegate JavaFX `StyleAttribute` to be wrapped.
 * @tparam T the attribute value type
 * @since JavaFX 24 (incubator)
 */
class StyleAttribute[T](override val delegate: jfxirm.StyleAttribute[T]) extends SFXDelegate[jfxirm.StyleAttribute[T]] {

  /** The attribute name. */
  def name: String = delegate.getName

  /** The class corresponding to the attribute value. */
  def valueType: Class[T] = delegate.getType

  /** Returns `true` if this instance is a character attribute. */
  def isCharacterAttribute: Boolean = delegate.isCharacterAttribute

  /** Returns `true` if this instance is a document attribute. */
  def isDocumentAttribute: Boolean = delegate.isDocumentAttribute

  /** Returns `true` if this instance is an inline node character attribute. */
  def isInlineNode: Boolean = delegate.isInlineNode

  /** Returns `true` if this instance is a paragraph attribute. */
  def isParagraphAttribute: Boolean = delegate.isParagraphAttribute
}
