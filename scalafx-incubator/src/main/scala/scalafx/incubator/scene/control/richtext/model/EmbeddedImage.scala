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
import scalafx.scene.Node

import scala.language.implicitConversions

object EmbeddedImage {

  /** Converts JavaFX `EmbeddedImage` to ScalaFX, found without an import. `null` is converted to `null`. */
  implicit def jfxEmbeddedImage2sfx(v: jfxirm.EmbeddedImage): EmbeddedImage =
    if (v != null) new EmbeddedImage(v) else null

  implicit def sfxEmbeddedImage2jfx(v: EmbeddedImage): jfxirm.EmbeddedImage = if (v != null) v.delegate else null

  /**
   * Sentinel value which can be passed to either `targetWidth` or `targetHeight` to indicate that the rendered
   * image dimension should be computed according to the image intrinsic aspect ratio.
   */
  val Auto: Double = jfxirm.EmbeddedImage.AUTO

  /**
   * Sentinel value which can be passed to `targetWidth` to indicate that the rendered image width should not exceed
   * the view's wrapped text width.
   */
  val FitWidth: Double = jfxirm.EmbeddedImage.FIT_WIDTH

  /**
   * Sentinel value which can be passed to `targetWidth` to indicate that the rendered image width should always
   * fit the view's wrapped text width.
   */
  val FitWidthAlways: Double = jfxirm.EmbeddedImage.FIT_WIDTH_ALWAYS

  /**
   * Creates a new `EmbeddedImage` instance while making a defensive copy of the `bytes` array.
   *
   * @param bytes           the image source, for instance, content of a PNG file
   * @param width           the original image width
   * @param height          the original image height
   * @param targetWidth     the target image width, or [[Auto]], [[FitWidth]], or [[FitWidthAlways]]
   * @param targetHeight    the target image height, or [[Auto]]
   * @param keepAspectRatio whether to preserve the image aspect ratio
   * @return the new instance
   */
  def of(
    bytes: Array[Byte],
    width: Double,
    height: Double,
    targetWidth: Double,
    targetHeight: Double,
    keepAspectRatio: Boolean
  ): EmbeddedImage =
    new EmbeddedImage(jfxirm.EmbeddedImage.of(bytes, width, height, targetWidth, targetHeight, keepAspectRatio))
}

/**
 * An attribute which allows an image to be embedded into the `RichTextModel`,
 * see [[StyleAttributeMap.EmbeddedImage]].
 *
 * Wraps [[https://openjfx.io/javadoc/27/jfx.incubator.richtext/jfx/incubator/scene/control/richtext/model/EmbeddedImage.html jfx.incubator.scene.control.richtext.model.EmbeddedImage]].
 *
 * @constructor Creates a new ScalaFX `EmbeddedImage` wrapping a JavaFX `EmbeddedImage`.
 * @param delegate JavaFX `EmbeddedImage` to be wrapped.
 * @since JavaFX 27 (incubator)
 */
class EmbeddedImage(override val delegate: jfxirm.EmbeddedImage) extends SFXDelegate[jfxirm.EmbeddedImage] {

  /** The original image width. */
  def width: Double = delegate.getWidth

  /** The original image height. */
  def height: Double = delegate.getHeight

  /** The target image width specification. */
  def targetWidth: Double = delegate.getTargetWidth

  /** The target image height specification. */
  def targetHeight: Double = delegate.getTargetHeight

  /** Indicates whether the aspect ratio of this image is preserved when scaling. */
  def isKeepAspectRatio: Boolean = delegate.isKeepAspectRatio

  /**
   * Creates a copy of this `EmbeddedImage` with the specified target width, height, and aspect ratio.
   *
   * @param targetWidth     the new target width
   * @param targetHeight    the new target height
   * @param keepAspectRatio whether to keep the aspect ratio
   */
  def copy(targetWidth: Double, targetHeight: Double, keepAspectRatio: Boolean): EmbeddedImage =
    new EmbeddedImage(delegate.copy(targetWidth, targetHeight, keepAspectRatio))

  /** Creates the node to be inserted into `RichTextArea`. */
  def createNode(): Node = delegate.createNode()
}
