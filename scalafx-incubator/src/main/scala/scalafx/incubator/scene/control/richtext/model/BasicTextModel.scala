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
import scalafx.incubator.scene.control.richtext.TextPos

import scala.language.implicitConversions

object BasicTextModel {

  /** Converts JavaFX `BasicTextModel` to ScalaFX, found without an import. `null` is converted to `null`. */
  implicit def jfxBasicTextModel2sfx(v: jfxirm.BasicTextModel): BasicTextModel =
    if (v != null) new BasicTextModel(v) else null

  implicit def sfxBasicTextModel2jfx(v: BasicTextModel): jfxirm.BasicTextModel = if (v != null) v.delegate else null
}

/**
 * A styled text model based on plain text paragraphs. This class provides no styling.
 *
 * Wraps [[https://openjfx.io/javadoc/27/jfx.incubator.richtext/jfx/incubator/scene/control/richtext/model/BasicTextModel.html jfx.incubator.scene.control.richtext.model.BasicTextModel]].
 *
 * @constructor Creates a new ScalaFX `BasicTextModel` wrapping a JavaFX `BasicTextModel`.
 * @param delegate JavaFX `BasicTextModel` to be wrapped. By default, an empty model with in-memory content.
 * @since JavaFX 24 (incubator)
 */
class BasicTextModel(override val delegate: jfxirm.BasicTextModel = new jfxirm.BasicTextModel)
    extends StyledTextModel(delegate)
    with SFXDelegate[jfxirm.BasicTextModel] {

  /**
   * Constructs an empty model with the specified content storage.
   *
   * @param content the content to use
   */
  def this(content: jfxirm.BasicTextModel.Content) = this(new jfxirm.BasicTextModel(content))

  /**
   * Inserts text at the specified position.
   *
   * @param p    the insertion position
   * @param text the text to insert
   */
  def insertText(p: TextPos, text: String): Unit = delegate.insertText(p, text)
}
