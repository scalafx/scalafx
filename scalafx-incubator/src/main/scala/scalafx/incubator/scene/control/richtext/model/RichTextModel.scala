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
import scalafx.beans.property.DoubleProperty
import scalafx.delegate.SFXDelegate

import scala.language.implicitConversions

object RichTextModel {

  /** Converts JavaFX `RichTextModel` to ScalaFX, found without an import. `null` is converted to `null`. */
  implicit def jfxRichTextModel2sfx(v: jfxirm.RichTextModel): RichTextModel =
    if (v != null) new RichTextModel(v) else null

  implicit def sfxRichTextModel2jfx(v: RichTextModel): jfxirm.RichTextModel = if (v != null) v.delegate else null

  /**
   * This value of [[RichTextModel.defaultTabStops]] results in a legacy behavior where the tab spacing corresponds
   * to 8 spaces.
   *
   * @since JavaFX 27 (incubator)
   */
  val DefaultTabStopsFixed: Double = jfxirm.RichTextModel.DEFAULT_TAB_STOPS_FIXED

  /**
   * This value of [[RichTextModel.defaultTabStops]] disables the default tab stops, making a tab characters appear
   * as a single space.
   *
   * @since JavaFX 27 (incubator)
   */
  val DefaultTabStopsDisabled: Double = jfxirm.RichTextModel.DEFAULT_TAB_STOPS_DISABLED
}

/**
 * Editable, in-memory styled text model based on a collection of styled segments.
 * This model is suitable for relatively small documents.
 *
 * Wraps [[https://openjfx.io/javadoc/27/jfx.incubator.richtext/jfx/incubator/scene/control/richtext/model/RichTextModel.html jfx.incubator.scene.control.richtext.model.RichTextModel]].
 *
 * @constructor Creates a new ScalaFX `RichTextModel` wrapping a JavaFX `RichTextModel`.
 * @param delegate JavaFX `RichTextModel` to be wrapped. By default, an empty model.
 * @since JavaFX 24 (incubator)
 */
class RichTextModel(override val delegate: jfxirm.RichTextModel = new jfxirm.RichTextModel)
    extends StyledTextModel(delegate)
    with SFXDelegate[jfxirm.RichTextModel] {

  /**
   * Specifies the default tab stop interval (in pixels) for tabs beyond the last stop provided by
   * the paragraph's [[StyleAttributeMap.TabStops]] attribute, if any.
   *
   * @since JavaFX 27 (incubator)
   */
  def defaultTabStops: DoubleProperty = delegate.defaultTabStopsProperty

  def defaultTabStops_=(v: Double): Unit = {
    defaultTabStops() = v
  }
}
