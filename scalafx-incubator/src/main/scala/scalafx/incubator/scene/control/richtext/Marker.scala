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
import scalafx.beans.property.ReadOnlyObjectProperty
import scalafx.delegate.SFXDelegate

import scala.language.implicitConversions

object Marker {

  /** Converts JavaFX `Marker` to ScalaFX, found without an import. `null` is converted to `null`. */
  implicit def jfxMarker2sfx(v: jfxir.Marker): Marker =
    if (v != null) new Marker(v) else null

  implicit def sfxMarker2jfx(v: Marker): jfxir.Marker = if (v != null) v.delegate else null
}

/**
 * Tracks the text position in a document in the presence of edits.
 * Obtain markers from the model, see [[scalafx.incubator.scene.control.richtext.model.StyledTextModel.marker]].
 *
 * Wraps [[https://openjfx.io/javadoc/27/jfx.incubator.richtext/jfx/incubator/scene/control/richtext/Marker.html jfx.incubator.scene.control.richtext.Marker]].
 *
 * @constructor Creates a new ScalaFX `Marker` wrapping a JavaFX `Marker`.
 * @param delegate JavaFX `Marker` to be wrapped.
 * @since JavaFX 24 (incubator)
 */
class Marker(override val delegate: jfxir.Marker) extends SFXDelegate[jfxir.Marker] {

  /** The text position tracked by this marker. */
  def textPos: ReadOnlyObjectProperty[jfxir.TextPos] = delegate.textPosProperty

  /** The paragraph index. */
  def index: Int = delegate.getIndex

  /** The offset within the paragraph. */
  def offset: Int = delegate.getOffset
}
