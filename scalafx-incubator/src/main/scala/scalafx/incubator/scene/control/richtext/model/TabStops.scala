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

import javafx.scene.text as jfxst
import jfx.incubator.scene.control.richtext.model as jfxirm
import scalafx.CoreIncludes.*
import scalafx.delegate.SFXDelegate
import scalafx.util.JavaConverters.*

import scala.language.implicitConversions

object TabStops {

  /** Converts JavaFX `TabStops` to ScalaFX, found without an import. `null` is converted to `null`. */
  implicit def jfxTabStops2sfx(v: jfxirm.TabStops): TabStops =
    if (v != null) new TabStops(v) else null

  implicit def sfxTabStops2jfx(v: TabStops): jfxirm.TabStops = if (v != null) v.delegate else null

  /**
   * Creates a `TabStops` instance from tab stop positions.
   *
   * @param positions the tab stop positions
   * @return the new instance
   */
  def of(positions: Double*): TabStops = new TabStops(jfxirm.TabStops.of(positions: _*))
}

/**
 * Encapsulates the tab stop positions within a paragraph.
 * Used with [[StyleAttributeMap.TabStops]] paragraph attribute.
 *
 * Wraps [[https://openjfx.io/javadoc/27/jfx.incubator.richtext/jfx/incubator/scene/control/richtext/model/TabStops.html jfx.incubator.scene.control.richtext.model.TabStops]].
 *
 * @constructor Creates a new ScalaFX `TabStops` wrapping a JavaFX `TabStops`.
 * @param delegate JavaFX `TabStops` to be wrapped.
 * @since JavaFX 27 (incubator)
 */
class TabStops(override val delegate: jfxirm.TabStops) extends SFXDelegate[jfxirm.TabStops] {

  /**
   * Creates a `TabStops` instance from JavaFX tab stops.
   *
   * @param stops the tab stops
   */
  def this(stops: Seq[jfxst.TabStop]) = this(new jfxirm.TabStops(stops.asJava))

  /** The tab stops. */
  def stops: Seq[jfxst.TabStop] = delegate.asScala.toSeq

  /** The tab stop positions. */
  def positions: Seq[Double] = delegate.asScala.map(_.getPosition).toSeq
}
