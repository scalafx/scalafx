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
import jfx.incubator.scene.control.richtext.model as jfxirm
import scalafx.CoreIncludes.*
import scalafx.delegate.SFXDelegate
import scalafx.incubator.scene.control.richtext.model.{CodeTextModel, RichParagraph}

import scala.language.implicitConversions

object SyntaxDecorator {

  /** Converts JavaFX `SyntaxDecorator` to ScalaFX, found without an import. `null` is converted to `null`. */
  implicit def jfxSyntaxDecorator2sfx(v: jfxir.SyntaxDecorator): SyntaxDecorator =
    if (v != null) new SyntaxDecorator(v) else null

  implicit def sfxSyntaxDecorator2jfx(v: SyntaxDecorator): jfxir.SyntaxDecorator = if (v != null) v.delegate else null

  /**
   * Creates a syntax decorator from Scala functions.
   *
   * {{{
   *   val decorator = SyntaxDecorator { (model, index) =>
   *     val text = model.plainText(index)
   *     val builder = RichParagraph.builder()
   *     ...
   *     builder.build()
   *   }
   * }}}
   *
   * @param paragraphFactory creates a `RichParagraph` for the paragraph with the given index in the model.
   *                         Called by the model when the paragraph needs to be rendered.
   * @param onChange         called when the text in the model changes, see [[SyntaxDecorator.Change]].
   *                         By default does nothing.
   * @return new syntax decorator
   */
  def apply(
    paragraphFactory: (CodeTextModel, Int) => RichParagraph,
    onChange: Change => Unit = _ => ()
  ): SyntaxDecorator = new SyntaxDecorator(new jfxir.SyntaxDecorator {
    override def createRichParagraph(model: jfxirm.CodeTextModel, index: Int): jfxirm.RichParagraph =
      paragraphFactory(new CodeTextModel(model), index).delegate

    override def handleChange(
      model: jfxirm.CodeTextModel,
      start: jfxir.TextPos,
      end: jfxir.TextPos,
      charsTop: Int,
      linesAdded: Int,
      charsBottom: Int
    ): Unit =
      onChange(Change(
        new CodeTextModel(model),
        new TextPos(start),
        new TextPos(end),
        charsTop,
        linesAdded,
        charsBottom
      ))
  })

  /**
   * A change in the model, passed to the `onChange` function of [[SyntaxDecorator.apply]].
   *
   * {{{
   *   SyntaxDecorator(
   *     paragraphFactory = (model, index) => highlight(model.plainText(index)),
   *     onChange = change => if (change.linesAdded > 0) invalidateCache()
   *   )
   * }}}
   *
   * @param model       the model
   * @param start       start of the affected range
   * @param end         end of the affected range
   * @param charsTop    number of characters added before any added paragraphs
   * @param linesAdded  number of paragraphs inserted
   * @param charsBottom number of characters added after any inserted paragraphs
   */
  case class Change(
    model: CodeTextModel,
    start: TextPos,
    end: TextPos,
    charsTop: Int,
    linesAdded: Int,
    charsBottom: Int
  )
}

/**
 * Syntax decorator, used by the [[CodeArea]] to style the text, for instance, to provide syntax highlighting.
 *
 * Wraps [[https://openjfx.io/javadoc/27/jfx.incubator.richtext/jfx/incubator/scene/control/richtext/SyntaxDecorator.html jfx.incubator.scene.control.richtext.SyntaxDecorator]].
 *
 * @constructor Creates a new ScalaFX `SyntaxDecorator` wrapping a JavaFX `SyntaxDecorator`.
 * @param delegate JavaFX `SyntaxDecorator` to be wrapped.
 * @since JavaFX 24 (incubator)
 */
class SyntaxDecorator(override val delegate: jfxir.SyntaxDecorator) extends SFXDelegate[jfxir.SyntaxDecorator] {

  /**
   * Creates a `RichParagraph` for the paragraph with the given index.
   *
   * @param model the model
   * @param index the paragraph index
   */
  def createRichParagraph(model: CodeTextModel, index: Int): RichParagraph =
    new RichParagraph(delegate.createRichParagraph(model, index))

  /**
   * Notifies the decorator about a change in the model.
   *
   * @param model       the model
   * @param start       start of the affected range
   * @param end         end of the affected range
   * @param charsTop    number of characters added before any added paragraphs
   * @param linesAdded  number of paragraphs inserted
   * @param charsBottom number of characters added after any inserted paragraphs
   */
  def handleChange(model: CodeTextModel, start: TextPos, end: TextPos, charsTop: Int, linesAdded: Int, charsBottom: Int)
    : Unit = delegate.handleChange(model, start, end, charsTop, linesAdded, charsBottom)
}
