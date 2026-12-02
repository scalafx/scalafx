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

import jfx.incubator.scene.control.richtext as jfxir
import jfx.incubator.scene.control.richtext.model as jfxirm
import scalafx.CoreIncludes.*
import scalafx.beans.property.ObjectProperty
import scalafx.delegate.SFXDelegate
import scalafx.incubator.scene.control.richtext.SyntaxDecorator

import scala.language.implicitConversions

object CodeTextModel {

  /** Converts JavaFX `CodeTextModel` to ScalaFX, found without an import. `null` is converted to `null`. */
  implicit def jfxCodeTextModel2sfx(v: jfxirm.CodeTextModel): CodeTextModel =
    if (v != null) new CodeTextModel(v) else null

  implicit def sfxCodeTextModel2jfx(v: CodeTextModel): jfxirm.CodeTextModel = if (v != null) v.delegate else null
}

/**
 * Editable plain text model with optional syntax highlighting for use with the `CodeArea` control.
 *
 * Wraps [[https://openjfx.io/javadoc/27/jfx.incubator.richtext/jfx/incubator/scene/control/richtext/model/CodeTextModel.html jfx.incubator.scene.control.richtext.model.CodeTextModel]].
 *
 * @constructor Creates a new ScalaFX `CodeTextModel` wrapping a JavaFX `CodeTextModel`.
 * @param delegate JavaFX `CodeTextModel` to be wrapped. By default, an empty model with in-memory content.
 * @since JavaFX 24 (incubator)
 */
class CodeTextModel(override val delegate: jfxirm.CodeTextModel = new jfxirm.CodeTextModel)
    extends BasicTextModel(delegate)
    with SFXDelegate[jfxirm.CodeTextModel] {

  /**
   * Constructs the model with the specified content storage.
   *
   * @param content the content to use
   */
  def this(content: jfxirm.BasicTextModel.Content) = this(new jfxirm.CodeTextModel(content))

  /** Syntax decorator applies styling to the plain text stored in the model, can be `null`. */
  def decorator: ObjectProperty[jfxir.SyntaxDecorator] = delegate.decoratorProperty

  def decorator_=(v: SyntaxDecorator): Unit = {
    decorator() = v
  }
}
