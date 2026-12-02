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

import java.text.DecimalFormat
import scala.language.implicitConversions

object LineNumberDecorator {

  /** Converts JavaFX `LineNumberDecorator` to ScalaFX, found without an import. `null` is converted to `null`. */
  implicit def jfxLineNumberDecorator2sfx(v: jfxir.LineNumberDecorator): LineNumberDecorator =
    if (v != null) new LineNumberDecorator(v) else null

  implicit def sfxLineNumberDecorator2jfx(v: LineNumberDecorator): jfxir.LineNumberDecorator =
    if (v != null) v.delegate else null
}

/**
 * Side decorator which shows paragraph (line) numbers.
 *
 * {{{
 *   richTextArea.leftDecorator = new LineNumberDecorator()
 * }}}
 *
 * Wraps [[https://openjfx.io/javadoc/27/jfx.incubator.richtext/jfx/incubator/scene/control/richtext/LineNumberDecorator.html jfx.incubator.scene.control.richtext.LineNumberDecorator]].
 *
 * @constructor Creates a new ScalaFX `LineNumberDecorator` wrapping a JavaFX `LineNumberDecorator`.
 * @param delegate JavaFX `LineNumberDecorator` to be wrapped.
 * @since JavaFX 24 (incubator)
 */
class LineNumberDecorator(override val delegate: jfxir.LineNumberDecorator = new jfxir.LineNumberDecorator)
    extends SideDecorator(delegate)
    with SFXDelegate[jfxir.LineNumberDecorator] {

  /**
   * Creates an instance with the specified number format.
   *
   * @param format the number format
   */
  def this(format: DecimalFormat) = this(new jfxir.LineNumberDecorator(format))
}
