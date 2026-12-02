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

object StyledInput {

  /** Converts JavaFX `StyledInput` to ScalaFX, found without an import. `null` is converted to `null`. */
  implicit def jfxStyledInput2sfx(v: jfxirm.StyledInput): StyledInput =
    if (v != null) new StyledInput(v) else null

  implicit def sfxStyledInput2jfx(v: StyledInput): jfxirm.StyledInput = if (v != null) v.delegate else null

  /** An empty `StyledInput`. */
  val Empty: StyledInput = new StyledInput(jfxirm.StyledInput.EMPTY)

  /**
   * Creates a plain text styled input with no style attributes.
   *
   * @param text the source text
   */
  def of(text: String): StyledInput = new StyledInput(jfxirm.StyledInput.of(text))

  /**
   * Creates a plain text styled input with the specified style.
   *
   * @param text  the source text
   * @param attrs the source style attributes
   */
  def of(text: String, attrs: jfxirm.StyleAttributeMap): StyledInput =
    new StyledInput(jfxirm.StyledInput.of(text, attrs))
}

/**
 * A source of styled text segments for the purposes of pasting, importing, or loading from an input stream.
 *
 * Wraps [[https://openjfx.io/javadoc/27/jfx.incubator.richtext/jfx/incubator/scene/control/richtext/model/StyledInput.html jfx.incubator.scene.control.richtext.model.StyledInput]].
 *
 * @constructor Creates a new ScalaFX `StyledInput` wrapping a JavaFX `StyledInput`.
 * @param delegate JavaFX `StyledInput` to be wrapped.
 * @since JavaFX 24 (incubator)
 */
class StyledInput(override val delegate: jfxirm.StyledInput) extends SFXDelegate[jfxirm.StyledInput] {

  /** Returns the next segment, or `None` if there are no more segments. */
  def nextSegment(): Option[StyledSegment] = Option(delegate.nextSegment()).map(new StyledSegment(_))

  /** Closes the input. */
  def close(): Unit = delegate.close()
}
