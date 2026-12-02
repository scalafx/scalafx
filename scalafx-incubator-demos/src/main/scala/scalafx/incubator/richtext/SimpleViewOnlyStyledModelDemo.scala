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

package scalafx.incubator.richtext

import javafx.scene as jfxs
import javafx.scene.layout as jfxsl
import scalafx.Includes.*
import scalafx.application.JFXApp3
import scalafx.application.JFXApp3.PrimaryStage
import scalafx.geometry.Insets
import scalafx.incubator.scene.control.richtext.RichTextArea
import scalafx.incubator.scene.control.richtext.RichTextIncludes.*
import scalafx.incubator.scene.control.richtext.model.{SimpleViewOnlyStyledModel, StyleAttributeMap}
import scalafx.scene.Scene
import scalafx.scene.control.Button
import scalafx.scene.layout.Region
import scalafx.scene.paint.Color
import scalafx.scene.text.TextAlignment

/**
 * Demonstrates a read-only document created with `SimpleViewOnlyStyledModel` (JavaFX incubator)
 * and displayed in a `RichTextArea`.
 *
 * Shows character attributes, paragraph attributes (alignment, bullets, indentation, tab stops),
 * highlights, wavy underlines, inline nodes, and a paragraph containing a region.
 *
 * Note that `RichTextArea` is a JavaFX incubator feature, its API may change in future releases.
 */
object SimpleViewOnlyStyledModelDemo extends JFXApp3 {

  override def start(): Unit = {

    val titleStyle = StyleAttributeMap.builder().setBold(true).setFontSize(24).setTextColor(Color.DarkSlateBlue).build()
    val heading    = StyleAttributeMap.builder().setBold(true).setFontSize(16).build()
    val bold       = StyleAttributeMap.of(StyleAttributeMap.Bold, true)
    val code       = StyleAttributeMap.builder().setFontFamily("Monospaced").setTextColor(Color.DarkRed).build()

    val centered = StyleAttributeMap.builder().setTextAlignment(TextAlignment.Center).setSpaceBelow(10).build()
    val bullet   = StyleAttributeMap.builder().setBullet("•").setSpaceLeft(20).build()
    val table    = StyleAttributeMap.builder().setTabStops(120, 240).build()

    val model = new SimpleViewOnlyStyledModel()
      // Title
      .addSegment("SimpleViewOnlyStyledModel", titleStyle)
      .setParagraphAttributes(centered)
      .nl()
      // Character styles
      .addSegment("Character styles", heading)
      .nl()
      .addSegment("Text can be ")
      .addSegment("bold", bold)
      .addSegment(", use a different ")
      .addSegment("font", code)
      .addSegment(", or be styled with CSS: ")
      .addWithInlineStyle("inline style", "-fx-fill: darkorange; -fx-font-style: italic;")
      .addSegment(".")
      .nl()
      // Highlights and wavy underline, offsets are relative to the start of the last paragraph
      .addSegment("Highlighted text and a speling mistake.")
      .highlight(0, 16, Color.Yellow.opacity(0.5))
      .addWavyUnderline(30, 7, Color.Red)
      .nl(2)
      // Bullets
      .addSegment("Paragraph attributes", heading)
      .nl()
      .addSegment("A bullet point")
      .setParagraphAttributes(bullet)
      .nl()
      .addSegment("Another bullet point")
      .setParagraphAttributes(bullet)
      .nl()
      // Tab stops
      .addSegment("Name\tType\tSince", bold)
      .setParagraphAttributes(table)
      .nl()
      .addSegment("RichTextArea\tcontrol\tJavaFX 24")
      .setParagraphAttributes(table)
      .nl()
      .addSegment("TabStops\tattribute\tJavaFX 27")
      .setParagraphAttributes(table)
      .nl(2)
      // Inline node and a paragraph containing a region
      .addSegment("Embedded nodes", heading)
      .nl()
      .addSegment("An inline button: ")
      .addNodeSegment(() => new Button("Click me") { onAction = _ => println("Button clicked") }: jfxs.Node)
      .nl()
      .addParagraph(() =>
        new Region {
          prefHeight = 20
          style = "-fx-background-color: linear-gradient(to right, lightblue, darkblue);"
        }: jfxsl.Region
      )

    stage = new PrimaryStage {
      title = "SimpleViewOnlyStyledModel Demo"
      scene = new Scene(600, 480) {
        root = new RichTextArea(model) {
          wrapText = true
          editable = false
          contentPadding = Insets(10)
        }
      }
    }
  }
}
