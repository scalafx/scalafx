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
import scalafx.CoreIncludes.*
import scalafx.delegate.SFXDelegate

import scala.language.implicitConversions

object TextPos {

  /** Converts JavaFX `TextPos` to ScalaFX, found without an import. `null` is converted to `null`. */
  implicit def jfxTextPos2sfx(v: jfxir.TextPos): TextPos =
    if (v != null) new TextPos(v) else null

  implicit def sfxTextPos2jfx(v: TextPos): jfxir.TextPos = if (v != null) v.delegate else null

  /**
   * Text position at the beginning of the document.
   */
  val Zero: TextPos = new TextPos(jfxir.TextPos.ZERO)

  /**
   * Creates a new text position in the leading bias.
   *
   * @param index  the paragraph index
   * @param offset the character offset
   * @return the new text position
   */
  def ofLeading(index: Int, offset: Int): TextPos = new TextPos(jfxir.TextPos.ofLeading(index, offset))
}

/**
 * An immutable position within the text.
 *
 * Wraps [[https://openjfx.io/javadoc/27/jfx.incubator.richtext/jfx/incubator/scene/control/richtext/TextPos.html jfx.incubator.scene.control.richtext.TextPos]].
 *
 * @constructor Creates a new ScalaFX `TextPos` wrapping a JavaFX `TextPos`.
 * @param delegate JavaFX `TextPos` to be wrapped.
 * @since JavaFX 24 (incubator)
 */
class TextPos(override val delegate: jfxir.TextPos) extends SFXDelegate[jfxir.TextPos] with Ordered[TextPos] {

  /**
   * Creates a new text position.
   *
   * @param index     the paragraph index
   * @param offset    the text offset within the paragraph
   * @param charIndex the character index
   * @param leading   true if leading
   */
  def this(index: Int, offset: Int, charIndex: Int, leading: Boolean) =
    this(new jfxir.TextPos(index, offset, charIndex, leading))

  /** The model paragraph index. */
  def index: Int = delegate.index

  /** The insert offset within the paragraph. */
  def offset: Int = delegate.offset

  /** The character index within the paragraph. */
  def charIndex: Int = delegate.charIndex

  /** Determines whether the text position is leading or trailing. */
  def isLeading: Boolean = delegate.isLeading

  /**
   * Returns `true` if the specified insertion point is the same as this position.
   *
   * @param p the text position to compare
   */
  def isSameInsertionIndex(p: TextPos): Boolean = delegate.isSameInsertionIndex(p)

  override def compare(that: TextPos): Int = delegate.compareTo(that.delegate)
}
