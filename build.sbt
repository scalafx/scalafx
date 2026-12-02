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

//
// Environment variables used by the build:
// GRAPHVIZ_DOT_PATH - Full path to Graphviz dot utility. If not defined, Scaladocs will be built without diagrams.
// JAR_BUILT_BY      - Name to be added to the Jar metadata field "Built-By" (defaults to System.getProperty("user.name")
//

import sbtrelease.ReleaseStateTransformations.*

// ScalaFX version is in `version.sbt`, it is updated by `sbt release`
val javaFXVersion = "27"
// Minimum Java version required by JavaFX, used for `-release` and for links to JDK API docs
val javaRelease = "25"

def versionTagName(version: String): String = s"v.$version"
def versionTagDir(version: String): String  = if (version.endsWith("SNAPSHOT")) "master" else versionTagName(version)

// Common settings, SBT 2 applies bare settings in build.sbt to all subprojects
scalafxSettings
mavenCentralSettings

// Release process, run with `sbt release`
releaseVersion     := ReleaseVersions.releaseVersion
releaseNextVersion := ReleaseVersions.nextVersion
releaseTagName     := versionTagName((ThisBuild / version).value)
releaseCrossBuild  := true
// Releases are made from `stable` branch, after `master` is merged into it.
// The release does not commit, tag, merge, or push, git commands that complete the release are printed at the end.
releaseProcess := ReleaseSteps.reportingFailures(
  "check git"                   -> ReleaseGit.checkGit,
  "check Central credentials"   -> ReleaseSteps.checkCentralCredentials,
  "check snapshot dependencies" -> checkSnapshotDependencies,
  "inquire versions"            -> inquireVersions,
  "check release notes"         -> ReleaseSteps.checkReleaseNotes,
  "check signing"               -> releaseStepTask(scalafxProject / SigningCheck.checkSigning),
  "clean"                       -> runClean,
  "test"                        -> runTest,
  "set release version"         -> setReleaseVersion,
  "publish signed artifacts"    -> releaseStepCommandAndRemaining("+publishSigned"),
  ReleaseSteps.UploadToCentral  -> releaseStepCommand("sonaRelease"),
  "update README.md"            -> ReleaseSteps.updateReadme,
  "print manual steps"          -> ReleaseGit.printManualSteps
)

// Drop a failed deployment on Sonatype Central Portal: `sbt "sonaDrop <deploymentId>"`
commands += SonaDrop.command

// Root project
lazy val scalafxProject = (project in file("."))
  .settings(
    name            := "scalafx-project",
    publishArtifact := false,
    publish / skip  := true
  )
  .settings(SigningCheck.settings) // `sbt checkSigning`, defined only here, so it runs once
  .aggregate(scalafx, scalafxIncubator, scalafxDemos, scalafxIncubatorDemos)

// ScalaFX project
lazy val scalafx = (project in file("scalafx")).settings(
  name        := "scalafx",
  description := "The ScalaFX framework"
)

// ScalaFX Incubator project, wrappers for JavaFX incubator modules, like `jfx.incubator.richtext`.
// Separate artifact, so the core ScalaFX does not depend on the JavaFX incubator modules.
// Scala 3 only, its API is still evolving.
lazy val scalafxIncubator = (project in file("scalafx-incubator")).settings(
  name        := "scalafx-incubator",
  description := "The ScalaFX wrappers for JavaFX incubator modules",
  libraryDependencies ++= (if (scalaBinaryVersion.value == "3") javafxIncubatorModules else Seq.empty),
  scala3OnlySettings
).dependsOn(scalafx % "compile;test->test")

// ScalaFX Demos project
lazy val scalafxDemos = (project in file("scalafx-demos")).settings(
  name        := "scalafx-demos",
  description := "The ScalaFX demonstrations",
  javaOptions ++= Seq(
    "-Xmx512M",
    "-Djavafx.verbose"
  ),
  publishArtifact := false,
  publish / skip  := true
).dependsOn(scalafx % "compile;test->test")

// ScalaFX Incubator Demos project, Scala 3 only, like ScalaFX Incubator
lazy val scalafxIncubatorDemos = (project in file("scalafx-incubator-demos")).settings(
  name               := "scalafx-incubator-demos",
  description := "The ScalaFX Incubator demonstrations",
  javaOptions ++= Seq(
    "-Xmx512M",
    "-Djavafx.verbose"
  ),
  publishArtifact := false,
  publish / skip  := true,
  scala3OnlySettings
).dependsOn(scalafxIncubator)

/**
 * Settings for a Scala 3 only project. It stays in the cross build, so `+test` and `+publishSigned` work
 * from the root project, but with Scala 2 it has no sources and is not published.
 */
lazy val scala3OnlySettings = Seq(
  Compile / unmanagedSourceDirectories := {
    if (scalaBinaryVersion.value == "3") (Compile / unmanagedSourceDirectories).value else Seq.empty
  },
  Test / unmanagedSourceDirectories := {
    if (scalaBinaryVersion.value == "3") (Test / unmanagedSourceDirectories).value else Seq.empty
  },
  publish / skip := (publish / skip).value || scalaBinaryVersion.value != "3"
)

val Scala2_12 = "2.12.21"
val Scala2_13 = "2.13.18"
val Scala3_3  = "3.3.9"

// Dependencies
lazy val javafxModuleNames = Seq("base", "controls", "fxml", "graphics", "media", "swing", "web")
lazy val javafxModules = javafxModuleNames.map(m => "org.openjfx" % s"javafx-$m" % javaFXVersion)
// JavaFX incubator modules, `jfx-incubator-richtext` depends on `jfx-incubator-input`
lazy val javafxIncubatorModules =
  Seq("input", "richtext")
    .map(m => "org.openjfx" % s"jfx-incubator-$m" % javaFXVersion)
lazy val scalaTestLib = "org.scalatest" %% "scalatest" % "3.2.20"

/**
 * Scaladoc 3 links to API docs of dependencies, `regex matching classpath entry::doc kind::URL`.
 * JDK and JavaFX docs are organized by module, so each module gets its own mapping.
 */
def externalDocMappings(scalaVersion: String): Seq[String] = {
  val jdkDocs = s"https://docs.oracle.com/en/java/javase/$javaRelease/docs/api"
  val javafxDocs = s"https://openjfx.io/javadoc/$javaFXVersion"
  Seq(s".*scala3?-library.*::scaladoc3::https://www.scala-lang.org/api/$scalaVersion/") ++
    javafxModuleNames.map(m => s".*javafx-$m-.*::javadoc::$javafxDocs/javafx.$m/") ++
    Seq(s".*jdk-jsobject-.*::javadoc::$javafxDocs/jdk.jsobject/") ++
    Seq("java.base", "java.desktop").map(m => s".*${m.replace(".", "\\.")}.*::javadoc::$jdkDocs/$m/")
}

// Settings shared by all projects, applied as bare settings at the top of this file
lazy val scalafxSettings = Seq(
  crossScalaVersions := Seq(Scala3_3, Scala2_13, Scala2_12),
  scalaVersion       := Scala3_3,
  scalacOptions ++= Seq("-unchecked", "-deprecation", "-encoding", "utf8", "-feature", "-release", javaRelease),
  scalacOptions ++= {
    scalaBinaryVersion.value match {
      case "3" => Seq("-source:3.3-migration", "-explain", "-explain-types")
      case _   => Seq("-Xcheckinit", "-Xsource:3", "-Xmigration")
    }
  },
  Compile / doc / name := "ScalaFX API",
  Compile / doc / scalacOptions ++= {
    scalaBinaryVersion.value match {
      case "2.12" | "2.13" =>
        Opts.doc.title("ScalaFX API") ++
          Opts.doc.version(version.value) ++
          Seq(
            "-sourcepath",
            baseDirectory.value.toString,
            "-doc-root-content",
            s"${baseDirectory.value}/src/main/scala/root-doc.creole",
            "-doc-source-url",
            s"https://github.com/scalafx/scalafx/tree/${versionTagDir(version.value)}/${baseDirectory.value.getName}/€{FILE_PATH}.scala",
            "-doc-footer",
            s"ScalaFX API v.${version.value}"
          ) ++
          (
            Option(System.getenv("GRAPHVIZ_DOT_PATH")) match {
              case Some(path) => Seq(
                  "-diagrams",
                  "-diagrams-dot-path",
                  path,
                  "-diagrams-debug"
                )
              case None => Seq.empty[String]
            }
          )
      case "3" =>
        Opts.doc.version(version.value) ++
          Seq(
            "-doc-root-content",
            // Scala 3 only projects keep it with the rest of the sources, in `src/main/scala`
            Seq("scala-3", "scala").map(d => baseDirectory.value / "src" / "main" / d / "root-doc.md")
              .find(_.exists).getOrElse(sys.error("root-doc.md not found")).toString,
            s"-source-links:github://scalafx/scalafx/${versionTagDir(version.value)}",
            "-external-mappings:" + externalDocMappings(scalaVersion.value).mkString(","),
            "-doc-footer",
            s"ScalaFX API v.${version.value}"
          )
      case _ => Seq.empty[String]
    }
  },
  // Scaladoc 3 does not accept `-source`, inherited from compile options, sbt would report it as unused
  Compile / doc / scalacOptions ~= (_.filterNot(_.startsWith("-source:"))),
  // Scaladoc 2 links to JavaFX API docs, each JavaFX jar mapped to its module docs (Scaladoc 3 uses `externalDocMappings`)
  Compile / doc / apiMappings ++= {
    val javafxDocs = s"https://openjfx.io/javadoc/$javaFXVersion"
    if (scalaBinaryVersion.value == "3") Map.empty
    else
      (Compile / dependencyClasspath).value.map(_.data).flatMap { jar =>
        javafxModuleNames.find(m => jar.name.startsWith(s"javafx-$m-")).map(m => jar -> uri(s"$javafxDocs/javafx.$m/"))
      }.toMap
  },
  // Add other dependencies
  libraryDependencies ++= javafxModules,
  // scala-reflect is only used by Scala 2.12 sources (ObservableBuffer.sort uses runtime reflection)
  libraryDependencies ++= {
    if (scalaBinaryVersion.value == "2.12") Seq("org.scala-lang" % "scala-reflect" % scalaVersion.value)
    else Seq.empty
  },
  libraryDependencies += scalaTestLib % Test,
  autoAPIMappings                    := true,
  manifestSetting,
  run / fork               := true,
  Test / fork              := true,
  Test / parallelExecution := false,
  // Run JavaFX in headless mode (JavaFX 26+), no xvfb/virtual display needed
  Test / javaOptions += "-Dglass.platform=headless"
)

lazy val manifestSetting = packageOptions += {
  Package.ManifestAttributes(
    "Created-By"               -> s"SBT ${sbtVersion.value}",
    "Built-By"                 -> Option(System.getenv("JAR_BUILT_BY")).getOrElse(System.getProperty("user.name")),
    "Build-Jdk"                -> System.getProperty("java.version"),
    "Specification-Title"      -> name.value,
    "Specification-Version"    -> version.value,
    "Specification-Vendor"     -> organization.value,
    "Implementation-Title"     -> name.value,
    "Implementation-Version"   -> version.value,
    "Implementation-Vendor-Id" -> organization.value,
    "Implementation-Vendor"    -> organization.value
  )
}

// Metadata needed by Maven Central
// See also https://maven.apache.org/pom.html#More_Project_Information
lazy val mavenCentralSettings = Seq(
  organization         := "org.scalafx",
  organizationName     := "ScalaFX",
  organizationHomepage := Option(uri("https://www.scalafx.org/")),
  homepage             := Option(uri("https://www.scalafx.org/")),
  startYear            := Option(2011),
  licenses := Seq(License("BSD-3-Clause", uri("https://github.com/scalafx/scalafx/blob/master/LICENSE.txt"))),
  scmInfo  := Option(ScmInfo(uri("https://github.com/scalafx/scalafx"), "scm:git:git@github.com:scalafx/scalafx.git")),
  pomIncludeRepository := { _ => false },
  publishTo            := {
    val centralSnapshots = "https://central.sonatype.com/repository/maven-snapshots/"
    if (isSnapshot.value)
      Option("central-portal-snapshots" at centralSnapshots)
    else
      localStaging.value
  },
  developers := List(
    Developer("rafael.afonso", "Rafael Afonso", "", uri("https://github.com/rafonso")),
    Developer("", "Mike Allen", "", uri("")),
    Developer("Alain.Fagot.Bearez", "Alain Béarez", "", uri("http://cua.li/TI/")),
    Developer("steveonjava", "Stephen Chin", "", uri("http://www.nighthacking.com/")),
    Developer("KevinCoghlan", "Kevin Coghlan", "", uri("http://www.kevincoghlan.com")),
    Developer("akauppi", "Asko Kauppi", "", uri("")),
    Developer("rladstaetter", "Robert Ladstätter", "", uri("")),
    Developer("peter.pilgrim", "Peter Pilgrim", "", uri("http://www.xenonique.co.uk/blog/")),
    Developer("", "Matthew Pocock", "", uri("")),
    Developer("sven.reimers", "Sven Reimers", "", uri("http://wiki.netbeans.org/SvenReimers/")),
    Developer("jpsacha", "Jarek Sacha", "", uri("https://github.com/jpsacha")),
    Developer("", "Curtis Stanford", "", uri("")),
    Developer("", "Facsimiler", "", uri("https://github.com/Facsimiler")),
    Developer("", "Romain DEP.", "", uri("https://github.com/rom1dep")),
    Developer("", "estanislaobosch", "", uri("https://github.com/estanislaobosch")),
    Developer("", "Ken McDonald", "", uri("https://github.com/KenMcDonald")),
    Developer("", "Brian Schlining", "", uri("https://www.mbari.org/schlining-brian/")),
    Developer("", "Yusuke Izawa", "", uri("https://github.com/3tty0n")),
    Developer("", "Roman Hargrave", "", uri("https://github.com/RomanHargrave")),
    Developer("", "Johannes Mockenhaupt", "", uri("https://github.com/jotomo")),
    Developer("", "Piotr Mardziel", "", uri("https://piotr.mardziel.com/")),
    Developer("", "nigredo-tori", "", uri("https://github.com/nigredo-tori")),
    Developer("", "Damian Bronecki", "", uri("https://github.com/dbronecki")),
    Developer("", "SwhGo_oN", "", uri("https://github.com/swhgoon")),
    Developer("", "Rajmahendra", "", uri("https://github.com/rajmahendra")),
    Developer("", "Sam Privett", "", uri("https://github.com/maspe36")),
    Developer("", "Eric Zoerner", "", uri("https://github.com/ezoerner")),
    Developer("", "Edward Samson", "", uri("https://github.com/esamson")),
    Developer("", "Emily Herbert", "", uri("https://github.com/emilyaherbert")),
    Developer("", "Brandon Stilson", "", uri("https://github.com/bbstilson")),
    Developer("", "Anatoly Trosinenko", "", uri("https://github.com/atrosinenko")),
    Developer("", "Mark Lewis", "", uri("https://github.com/MarkCLewis")),
    Developer("", "Jeansen", "", uri("https://github.com/Jeansen")),
    Developer("", "Renato Cavalcanti", "", uri("")),
    Developer("", "luc", "", uri("")),
    Developer("", "Prasanna Kumar", "", uri("")),
    Developer("", "Tani", "", uri("")),
    Developer("", "Daniel Alves", "", uri("")),
    Developer("", "Danila", "", uri("")),
    Developer("", "Massimo Redaelli", "", uri("")),
    Developer("", "Benedict Lee", "", uri("")),
    Developer("", "Kris Allen", "", uri("https://github.com/kdallen25")),
    Developer("", "Seth Tisue", "", uri("https://github.com/SethTisue")),
    Developer("", "Samuel Bernard", "", uri("https://github.com/s-bernard")),
    Developer("", "Liam Skirrow", "", uri("https://github.com/LiamSkirrow")),
    Developer("", "philwalk", "", uri("https://github.com/philwalk")),
    Developer("", "P.J. Henning", "", uri("https://github.com/pjhenning")),
    Developer("", "Tobias Roeser", "", uri("https://github.com/lefou")),
    Developer("", "RumbleTumbleKid", "", uri("https://github.com/RumbleTumbleKid"))
  )
)
