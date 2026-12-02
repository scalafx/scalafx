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
import scalafx.delegate.SFXDelegate
import scalafx.incubator.scene.control.richtext.TextPos

import scala.language.implicitConversions

object ContentChange {

  /** Converts JavaFX `ContentChange` to ScalaFX, found without an import. `null` is converted to `null`. */
  implicit def jfxContentChange2sfx(v: jfxirm.ContentChange): ContentChange =
    if (v != null) new ContentChange(v) else null

  implicit def sfxContentChange2jfx(v: ContentChange): jfxirm.ContentChange = if (v != null) v.delegate else null

  /**
   * Creates a content change event which corresponds to an edit.
   *
   * @param start       start of the affected range
   * @param end         end of the affected range
   * @param top         number of characters added before any added paragraphs
   * @param linesAdded  number of paragraphs inserted
   * @param bottom      number of characters added after any inserted paragraphs
   */
  def ofEdit(start: TextPos, end: TextPos, top: Int, linesAdded: Int, bottom: Int): ContentChange =
    new ContentChange(jfxirm.ContentChange.ofEdit(start, end, top, linesAdded, bottom))

  /**
   * Creates a content change event which corresponds to a style change.
   *
   * @param start start of the affected range
   * @param end   end of the affected range
   */
  def ofStyleChange(start: TextPos, end: TextPos): ContentChange =
    new ContentChange(jfxirm.ContentChange.ofStyleChange(start, end))
}

/**
 * Describes a change in the [[StyledTextModel]], an edit or a style change.
 *
 * Wraps [[https://openjfx.io/javadoc/27/jfx.incubator.richtext/jfx/incubator/scene/control/richtext/model/ContentChange.html jfx.incubator.scene.control.richtext.model.ContentChange]].
 *
 * @constructor Creates a new ScalaFX `ContentChange` wrapping a JavaFX `ContentChange`.
 * @param delegate JavaFX `ContentChange` to be wrapped.
 * @since JavaFX 24 (incubator)
 */
class ContentChange(override val delegate: jfxirm.ContentChange) extends SFXDelegate[jfxirm.ContentChange] {

  /** Start of the affected range. */
  def start: TextPos = new TextPos(delegate.getStart)

  /** End of the affected range. */
  def end: TextPos = new TextPos(delegate.getEnd)

  /** Number of characters added before any added paragraphs, 0 for a style change. */
  def charsAddedTop: Int = delegate.getCharsAddedTop

  /** Number of paragraphs inserted, 0 for a style change. */
  def linesAdded: Int = delegate.getLinesAdded

  /** Number of characters added after any inserted paragraphs, 0 for a style change. */
  def charsAddedBottom: Int = delegate.getCharsAddedBottom

  /** `true` if the change is an edit, `false` if it is a style change. */
  def isEdit: Boolean = delegate.isEdit
}
