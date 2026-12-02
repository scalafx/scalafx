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

object SelectionSegment {

  /** Converts JavaFX `SelectionSegment` to ScalaFX, found without an import. `null` is converted to `null`. */
  implicit def jfxSelectionSegment2sfx(v: jfxir.SelectionSegment): SelectionSegment =
    if (v != null) new SelectionSegment(v) else null

  implicit def sfxSelectionSegment2jfx(v: SelectionSegment): jfxir.SelectionSegment =
    if (v != null) v.delegate else null
}

/**
 * Represents a selection segment, the text between the anchor and the caret positions.
 *
 * Wraps [[https://openjfx.io/javadoc/27/jfx.incubator.richtext/jfx/incubator/scene/control/richtext/SelectionSegment.html jfx.incubator.scene.control.richtext.SelectionSegment]].
 *
 * @constructor Creates a new ScalaFX `SelectionSegment` wrapping a JavaFX `SelectionSegment`.
 * @param delegate JavaFX `SelectionSegment` to be wrapped.
 * @since JavaFX 24 (incubator)
 */
class SelectionSegment(override val delegate: jfxir.SelectionSegment) extends SFXDelegate[jfxir.SelectionSegment] {

  /**
   * Constructs the selection segment.
   *
   * @param anchor the anchor position, must not be null
   * @param caret  the caret position, must not be null
   */
  def this(anchor: TextPos, caret: TextPos) = this(new jfxir.SelectionSegment(anchor, caret))

  /** The selection anchor position. */
  def anchor: TextPos = new TextPos(delegate.getAnchor)

  /** The caret position. */
  def caret: TextPos = new TextPos(delegate.getCaret)

  /** The position which is closer to the start of the document. */
  def min: TextPos = new TextPos(delegate.getMin)

  /** The position which is closer to the end of the document. */
  def max: TextPos = new TextPos(delegate.getMax)

  /** Returns `true` if the anchor and the caret are at the same position. */
  def isCollapsed: Boolean = delegate.isCollapsed
}
