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

  /**
   * Converts JavaFX `StyleAttribute` to ScalaFX, found without an import. `null` is converted to `null`.
   * Attribute values are not converted, the value type stays the JavaFX one, for instance, `java.lang.Boolean`.
   * Standard attributes with Scala value types are in [[StyleAttributeMap$ StyleAttributeMap]].
   */
  implicit def jfxStyleAttribute2sfx[T](v: jfxirm.StyleAttribute[T]): StyleAttribute[T] =
    if (v != null) new StyleAttribute[T](v) else null

  implicit def sfxStyleAttribute2jfx(v: StyleAttribute[?]): jfxirm.StyleAttribute[?] =
    if (v != null) v.delegate else null

  /**
   * Creates a ScalaFX attribute with values of Scala type `S` wrapping a JavaFX attribute with values of type `J`,
   * for instance, `S = Boolean` for `J = java.lang.Boolean`.
   *
   * @param attribute JavaFX attribute
   * @param toJfx     converts a ScalaFX value to JavaFX, it should convert `null` to `null`
   * @param toSfx     converts a JavaFX value to ScalaFX, it is never called with `null`
   * @tparam S Scala value type
   * @tparam J JavaFX value type
   */
  def converted[S, J](attribute: jfxirm.StyleAttribute[J], toJfx: S => J, toSfx: J => S): StyleAttribute[S] =
    new StyleAttribute[S](attribute, toJfx, v => toSfx(v.asInstanceOf[J]))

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
 * The type parameter `T` is the type of values in ScalaFX API, for instance, `Boolean` for `StyleAttributeMap.Bold`.
 * It may differ from the value type of the wrapped JavaFX attribute (`java.lang.Boolean`), values are converted
 * when they are passed to, or read from, JavaFX.
 *
 * @constructor Creates a new ScalaFX `StyleAttribute`, use [[StyleAttribute$.converted]] for attributes
 *              with converted values.
 * @param delegate JavaFX `StyleAttribute` to be wrapped.
 * @tparam T the attribute value type
 * @since JavaFX 24 (incubator)
 */
class StyleAttribute[T] private[model] (
  override val delegate: jfxirm.StyleAttribute[?],
  toJfxValue: T => Any,
  toSfxValue: Any => T
) extends SFXDelegate[jfxirm.StyleAttribute[?]] {

  /**
   * Creates a new ScalaFX `StyleAttribute` wrapping a JavaFX `StyleAttribute`, values are not converted.
   *
   * @param delegate JavaFX `StyleAttribute` to be wrapped.
   */
  def this(delegate: jfxirm.StyleAttribute[T]) = this(delegate, v => v, v => v.asInstanceOf[T])

  /** The wrapped JavaFX attribute, typed for passing JavaFX values. */
  private[model] def jfxAttribute: jfxirm.StyleAttribute[AnyRef] = delegate.asInstanceOf[jfxirm.StyleAttribute[AnyRef]]

  /** Converts a value to the JavaFX value type. */
  private[model] def jfxValue(v: T): AnyRef = toJfxValue(v).asInstanceOf[AnyRef]

  /** Converts a non `null` value from the JavaFX value type. */
  private[model] def sfxValue(v: Any): T = toSfxValue(v)

  /** The attribute name. */
  def name: String = delegate.getName

  /** The class of the attribute value in JavaFX, for instance, `java.lang.Boolean` for `StyleAttributeMap.Bold`. */
  def valueType: Class[?] = delegate.getType

  /** Returns `true` if this instance is a character attribute. */
  def isCharacterAttribute: Boolean = delegate.isCharacterAttribute

  /** Returns `true` if this instance is a document attribute. */
  def isDocumentAttribute: Boolean = delegate.isDocumentAttribute

  /** Returns `true` if this instance is an inline node character attribute. */
  def isInlineNode: Boolean = delegate.isInlineNode

  /** Returns `true` if this instance is a paragraph attribute. */
  def isParagraphAttribute: Boolean = delegate.isParagraphAttribute
}
