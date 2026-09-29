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

import scalafx.Includes.*
import scalafx.application.JFXApp3
import scalafx.application.JFXApp3.PrimaryStage
import scalafx.incubator.scene.control.richtext.RichTextIncludes.*
import scalafx.incubator.scene.control.richtext.model.{RichParagraph, StyleAttributeMap}
import scalafx.incubator.scene.control.richtext.{CodeArea, SyntaxDecorator}
import scalafx.scene.Scene
import scalafx.scene.control.{CheckBox, ToolBar}
import scalafx.scene.layout.BorderPane
import scalafx.scene.paint.Color
import scalafx.scene.text.Font

/**
 * Demonstrates use of the `CodeArea` (JavaFX incubator) with a simple Scala syntax highlighting.
 *
 * Syntax highlighting is implemented by a `SyntaxDecorator` that creates a `RichParagraph`,
 * with styled segments, for each line of the text.
 *
 * Note that `CodeArea` is a JavaFX incubator feature, its API may change in future releases.
 */
object CodeAreaDemo extends JFXApp3 {

  private val Keywords = Set(
    "abstract",
    "case",
    "catch",
    "class",
    "def",
    "do",
    "else",
    "extends",
    "false",
    "final",
    "finally",
    "for",
    "if",
    "implicit",
    "import",
    "lazy",
    "match",
    "new",
    "null",
    "object",
    "override",
    "package",
    "private",
    "protected",
    "return",
    "sealed",
    "super",
    "this",
    "throw",
    "trait",
    "true",
    "try",
    "type",
    "val",
    "var",
    "while",
    "with",
    "yield"
  )

  private val KeywordStyle = StyleAttributeMap.builder().setBold(true).setTextColor(Color.DarkMagenta).build()
  private val StringStyle  = StyleAttributeMap.of(StyleAttributeMap.TextColor, Color.DarkGreen)
  private val NumberStyle  = StyleAttributeMap.of(StyleAttributeMap.TextColor, Color.Blue)
  private val CommentStyle = StyleAttributeMap.builder().setItalic(true).setTextColor(Color.Gray).build()

  /** Tokens to highlight: line comments, strings, numbers, and words (that may be keywords). */
  private val TokenRegex = """//.*|"(?:[^"\\]|\\.)*"?|\b\d+(?:\.\d+)?\b|\b\w+\b""".r

  /** Creates a styled paragraph from a line of code. */
  private def highlight(text: String): RichParagraph = {
    val builder = RichParagraph.builder()
    var last    = 0
    for (m <- TokenRegex.findAllMatchIn(text)) {
      val token = m.matched
      val style =
        if (token.startsWith("//")) Some(CommentStyle)
        else if (token.startsWith("\"")) Some(StringStyle)
        else if (token.head.isDigit) Some(NumberStyle)
        else if (Keywords.contains(token)) Some(KeywordStyle)
        else None
      style.foreach { s =>
        if (m.start > last) builder.addSegment(text, last, m.start, StyleAttributeMap.Empty)
        builder.addSegment(text, m.start, m.end, s)
        last = m.end
      }
    }
    if (last < text.length) builder.addSegment(text, last, text.length, StyleAttributeMap.Empty)
    builder.build()
  }

  private val SampleCode =
    """|package demo
       |
       |// A simple ScalaFX application
       |object HelloWorld extends JFXApp3 {
       |  override def start(): Unit = {
       |    val greeting = "Hello, World!"
       |    stage = new PrimaryStage {
       |      title = greeting
       |      scene = new Scene(300, 200) {
       |        root = new Label(greeting)
       |      }
       |    }
       |  }
       |}
       |""".stripMargin

  override def start(): Unit = {

    val codeArea = new CodeArea {
      lineNumbersEnabled = true
      font = Font.font("Monospaced", 14)
      tabSize = 2
      highlightCurrentParagraph = true
      syntaxDecorator = SyntaxDecorator((model, index) => highlight(model.plainText(index)))
    }
    codeArea.text = SampleCode

    val lineNumbersCheckBox = new CheckBox("Line numbers") {
      selected <==> codeArea.lineNumbersEnabled
    }
    val wrapCheckBox = new CheckBox("Wrap text") {
      selected <==> codeArea.wrapText
    }

    stage = new PrimaryStage {
      title = "CodeArea Demo"
      scene = new Scene(640, 420) {
        root = new BorderPane {
          top = new ToolBar {
            items = Seq(lineNumbersCheckBox, wrapCheckBox)
          }
          center = codeArea
        }
      }
    }

    codeArea.requestFocus()
  }
}
