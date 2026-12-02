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
import scalafx.delegate.{SFXEnumDelegate, SFXEnumDelegateCompanion}

import scala.language.implicitConversions

object LineEnding extends SFXEnumDelegateCompanion[jfxir.LineEnding, LineEnding] {

  /** Converts JavaFX `LineEnding` to ScalaFX, found without an import. `null` is converted to `null`. */
  implicit def jfxLineEnding2sfx(v: jfxir.LineEnding): LineEnding =
    jfxEnum2sfx(v)

  /** Carriage return, `"\r"`. */
  case object CR extends LineEnding(jfxir.LineEnding.CR)

  /** Carriage return followed by line feed, `"\r\n"`. */
  case object CRLF extends LineEnding(jfxir.LineEnding.CRLF)

  /** Line feed, `"\n"`. */
  case object LF extends LineEnding(jfxir.LineEnding.LF)

  /** Contain constants which will be the source for `values` List */
  override protected def unsortedValues: Array[LineEnding] = Array(CR, CRLF, LF)

  /**
   * Returns the platform-specific line ending, as determined by the `line.separator` system property.
   */
  def system(): LineEnding = jfxEnum2sfx(jfxir.LineEnding.system())
}

/**
 * Specifies the line ending characters.
 *
 * Wraps [[https://openjfx.io/javadoc/27/jfx.incubator.richtext/jfx/incubator/scene/control/richtext/LineEnding.html jfx.incubator.scene.control.richtext.LineEnding]].
 *
 * @since JavaFX 26 (incubator)
 */
sealed abstract class LineEnding(override val delegate: jfxir.LineEnding) extends SFXEnumDelegate[jfxir.LineEnding] {

  /** Returns the line ending characters. */
  def text: String = delegate.getText
}
