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

import javafx.scene as jfxs
import jfx.incubator.scene.control.richtext as jfxir
import scalafx.CoreIncludes.*
import scalafx.delegate.SFXDelegate
import scalafx.scene.Node

import scala.language.implicitConversions

object SideDecorator {

  /** Converts JavaFX `SideDecorator` to ScalaFX, found without an import. `null` is converted to `null`. */
  implicit def jfxSideDecorator2sfx(v: jfxir.SideDecorator): SideDecorator =
    if (v != null) new SideDecorator(v) else null

  implicit def sfxSideDecorator2jfx(v: SideDecorator): jfxir.SideDecorator = if (v != null) v.delegate else null

  /**
   * Creates a side decorator from Scala functions.
   *
   * {{{
   *   val decorator = SideDecorator(
   *     prefWidth = _ => 20,
   *     node = index => new Label(if (index % 2 == 0) "*" else "")
   *   )
   * }}}
   *
   * @param prefWidth       computes the preferred width of the decorator, given the width of the view
   * @param node            creates a node for the paragraph with the given index
   * @param measurementNode creates a node for measuring the height of the paragraph with the given index.
   *                        By default uses the `node` function.
   * @return new side decorator
   */
  def apply(
    prefWidth: Double => Double,
    node: Int => Node,
    measurementNode: Option[Int => Node] = None
  ): SideDecorator = new SideDecorator(new jfxir.SideDecorator {
    override def getPrefWidth(viewWidth: Double): Double   = prefWidth(viewWidth)
    override def getMeasurementNode(index: Int): jfxs.Node = measurementNode.getOrElse(node)(index)
    override def getNode(index: Int): jfxs.Node            = node(index)
  })
}

/**
 * Paragraph decorator, such as line numbers, placed on the left or right side of the `RichTextArea`,
 * see [[RichTextArea.leftDecorator]] and [[RichTextArea.rightDecorator]].
 *
 * Wraps [[https://openjfx.io/javadoc/27/jfx.incubator.richtext/jfx/incubator/scene/control/richtext/SideDecorator.html jfx.incubator.scene.control.richtext.SideDecorator]].
 *
 * @constructor Creates a new ScalaFX `SideDecorator` wrapping a JavaFX `SideDecorator`.
 * @param delegate JavaFX `SideDecorator` to be wrapped.
 * @since JavaFX 24 (incubator)
 */
class SideDecorator(override val delegate: jfxir.SideDecorator) extends SFXDelegate[jfxir.SideDecorator] {

  /**
   * Returns the preferred width of the decorator.
   *
   * @param viewWidth the width of the view
   */
  def prefWidth(viewWidth: Double): Double = delegate.getPrefWidth(viewWidth)

  /**
   * Creates a node for measuring the height of the paragraph with the given index.
   *
   * @param index the paragraph index
   */
  def measurementNode(index: Int): Node = delegate.getMeasurementNode(index)

  /**
   * Creates a node for the paragraph with the given index.
   *
   * @param index the paragraph index
   */
  def node(index: Int): Node = delegate.getNode(index)
}
