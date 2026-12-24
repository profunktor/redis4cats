import sbt.*

object Dependencies {

  object V {
    val cats       = "2.13.0"
    val catsEffect = "3.7.1"
    val circe      = "0.14.17"
    val fs2        = "3.16.0"
    val log4cats   = "2.8.0"
    val keyPool    = "0.4.12"

    val lettuce = "7.8.0.RELEASE"

    val logback = "1.6.10"

    val munit           = "1.3.7"
    val munitScalacheck = "1.3.1"

  }

  object Libraries {
    def cats(artifact: String): ModuleID     = "org.typelevel" %% s"cats-$artifact"     % V.cats
    def log4cats(artifact: String): ModuleID = "org.typelevel" %% s"log4cats-$artifact" % V.log4cats

    val catsEffectKernel = "org.typelevel" %% "cats-effect-kernel" % V.catsEffect
    val fs2Core          = "co.fs2"        %% "fs2-core"           % V.fs2
    val keyPool          = "org.typelevel" %% "keypool"            % V.keyPool

    val log4CatsCore = log4cats("core")

    val redisClient = "io.lettuce" % "lettuce-core" % V.lettuce

    val literally = "org.typelevel" %% "literally" % "1.2.0"

    // Examples libraries
    val catsEffect    = "org.typelevel" %% "cats-effect"     % V.catsEffect
    val circeCore     = "io.circe"      %% "circe-core"      % V.circe
    val circeGeneric  = "io.circe"      %% "circe-generic"   % V.circe
    val circeParser   = "io.circe"      %% "circe-parser"    % V.circe
    val log4CatsSlf4j = log4cats("slf4j")
    val logback       = "ch.qos.logback" % "logback-classic" % V.logback

    // Testing libraries
    val catsLaws        = cats("core")
    val catsTestKit     = cats("testkit")
    val munitCore       = "org.scalameta" %% "munit"            % V.munit
    val munitScalacheck = "org.scalameta" %% "munit-scalacheck" % V.munitScalacheck
  }

}
