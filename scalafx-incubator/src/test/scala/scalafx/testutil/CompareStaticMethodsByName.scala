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

package scalafx.testutil

import java.lang.reflect.Modifier

/**
 * Compares static methods of JavaFX and ScalaFX classes by name only.
 *
 * The default comparison requires the same parameter classes as JavaFX. Incubator factory methods intentionally take
 * ScalaFX and Scala types, for instance, ScalaFX `StyleAttributeMap` or `() => Node` instead of a JavaFX `Supplier`.
 */
trait CompareStaticMethodsByName extends AbstractComparator {

  override def compareStaticMethods(javaClass: Class[?], scalaClass: Class[?]): Unit = {
    def staticNames(c: Class[?]) =
      c.getMethods.toSeq.filter(m => Modifier.isStatic(m.getModifiers)).map(_.getName).toSet
    val missing = staticNames(javaClass) -- staticNames(scalaClass) -- Set("values", "valueOf")
    assert(missing.isEmpty, "Missing Static Methods: " + missing.mkString(", "))
  }
}
