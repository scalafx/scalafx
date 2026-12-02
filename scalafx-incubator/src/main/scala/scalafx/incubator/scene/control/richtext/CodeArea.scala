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

import javafx.css as jfxcss
import javafx.scene.text as jfxst
import jfx.incubator.scene.control.richtext as jfxir
import scalafx.CoreIncludes.*
import scalafx.beans.property.{BooleanProperty, DoubleProperty, IntegerProperty, ObjectProperty}
import scalafx.delegate.SFXDelegate
import scalafx.incubator.scene.control.richtext.model.CodeTextModel
import scalafx.scene.text.Font
import scalafx.util.JavaConverters.*

import scala.collection.mutable
import scala.language.implicitConversions

object CodeArea {

  /** Converts JavaFX `CodeArea` to ScalaFX, found without an import. `null` is converted to `null`. */
  implicit def jfxCodeArea2sfx(v: jfxir.CodeArea): CodeArea =
    if (v != null) new CodeArea(v) else null

  implicit def sfxCodeArea2jfx(v: CodeArea): jfxir.CodeArea = if (v != null) v.delegate else null

  /** The CSS metadata associated with this class. */
  def classCssMetaData: mutable.Buffer[jfxcss.CssMetaData[_ <: jfxcss.Styleable, _]] =
    jfxir.CodeArea.getClassCssMetaData.asScala
}

/**
 * `CodeArea` is an editable text component which supports styling (for example, syntax highlighting)
 * of plain text. Unlike its base class `RichTextArea`, the `CodeArea` requires a special kind of model,
 * a [[scalafx.incubator.scene.control.richtext.model.CodeTextModel CodeTextModel]].
 *
 * {{{
 *   val codeArea = new CodeArea {
 *     lineNumbersEnabled = true
 *     syntaxDecorator = SyntaxDecorator { (model, index) => ... }
 *   }
 *   codeArea.text = "val x = 1"
 * }}}
 *
 * Wraps [[https://openjfx.io/javadoc/27/jfx.incubator.richtext/jfx/incubator/scene/control/richtext/CodeArea.html jfx.incubator.scene.control.richtext.CodeArea]].
 *
 * Note that the `CodeArea` is an incubator feature of JavaFX. Its API may change in future releases.
 *
 * @constructor Creates a new ScalaFX `CodeArea` wrapping a JavaFX `CodeArea`.
 * @param delegate JavaFX `CodeArea` to be wrapped. By default, an instance with the default `CodeTextModel`.
 * @since JavaFX 24 (incubator)
 */
class CodeArea(override val delegate: jfxir.CodeArea = new jfxir.CodeArea)
    extends RichTextArea(delegate)
    with SFXDelegate[jfxir.CodeArea] {

  /**
   * Creates a `CodeArea` with the specified model.
   *
   * @param model the model to use
   */
  def this(model: CodeTextModel) = this(new jfxir.CodeArea(model))

  /**
   * The syntax decorator of the `CodeTextModel`, or `null` if the model is `null`.
   */
  def syntaxDecorator: SyntaxDecorator = delegate.getSyntaxDecorator

  /**
   * Sets the syntax decorator in the `CodeTextModel`. Nothing is done if the model is `null`.
   *
   * @param v the syntax decorator
   */
  def syntaxDecorator_=(v: SyntaxDecorator): Unit = delegate.setSyntaxDecorator(v)

  /**
   * Determines whether to show line numbers. Toggling this property results in changes made to
   * the `leftDecorator` property, so the application code should not bind or modify that property.
   * Default value is `false`.
   */
  def lineNumbersEnabled: BooleanProperty = delegate.lineNumbersEnabledProperty

  def lineNumbersEnabled_=(v: Boolean): Unit = {
    lineNumbersEnabled() = v
  }

  /**
   * The size of a tab stop in spaces. Values less than 1 are treated as 1.
   * Can be styled with CSS using `-fx-tab-size` name. Default value is 8.
   */
  def tabSize: IntegerProperty = delegate.tabSizeProperty

  def tabSize_=(v: Int): Unit = {
    tabSize() = v
  }

  /**
   * The font to use for text in the `CodeArea`.
   * Can be styled with CSS using `-fx-font` name. Default value is the Monospaced font with the default size.
   */
  def font: ObjectProperty[jfxst.Font] = delegate.fontProperty

  def font_=(v: Font): Unit = {
    font() = v
  }

  /**
   * Defines the vertical space in pixels between lines.
   * Can be styled with CSS using `-fx-line-spacing` name. Default value is 0.
   */
  def lineSpacing: DoubleProperty = delegate.lineSpacingProperty

  def lineSpacing_=(v: Double): Unit = {
    lineSpacing() = v
  }

  /**
   * The plain text. Returns an empty string when the model is `null`.
   */
  def text: String = delegate.getText

  /**
   * Replaces text in this `CodeArea`. The caret gets reset to the start of the document and the selection
   * gets cleared.
   *
   * @param v the text string
   */
  def text_=(v: String): Unit = delegate.setText(v)
}
