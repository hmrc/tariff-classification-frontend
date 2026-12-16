import sbt.*

object AppDependencies {

  private val hmrcMongoPlayVersion = "2.15.0"
  private val bootstrapPlayVersion = "10.10.0"
  private lazy val logbackVersion  = "1.6.8"

  private val compile: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"                  %% "play-frontend-hmrc-play-30" % "13.19.0",
    "uk.gov.hmrc"                  %% "bootstrap-frontend-play-30" % bootstrapPlayVersion,
    "uk.gov.hmrc.mongo"            %% "hmrc-mongo-play-30"         % hmrcMongoPlayVersion,
    "org.typelevel"                %% "cats-core"                  % "2.13.0",
    "com.github.blemale"           %% "scaffeine"                  % "5.3.0",
    "com.fasterxml.jackson.module" %% "jackson-module-scala"       % "2.23.1",
    "org.apache.pekko"             %% "pekko-connectors-csv"       % "1.0.2",
    "commons-io"                    % "commons-io"                 % "2.22.0",
    "org.apache.xmlgraphics"        % "fop"                        % "2.12",
    "net.sf.saxon"                  % "Saxon-HE"                   % "13.1"
  )

  private val test: Seq[ModuleID] = Seq(
    "org.scalatestplus" %% "scalacheck-1-18"        % "3.2.19.0",
    "uk.gov.hmrc"       %% "bootstrap-test-play-30" % bootstrapPlayVersion,
    "org.apache.pdfbox"  % "pdfbox"                 % "3.0.8"
  ).map(_ % Test)

  // Temporary overrides to address CVE-2026-104721.
  // Remove once Play/Bootstrap includes patched Logback dependencies.
  val overrides: Seq[ModuleID] = Seq(
    "ch.qos.logback" % "logback-classic" % logbackVersion,
    "ch.qos.logback" % "logback-core"    % logbackVersion
  )

  def apply(): Seq[ModuleID] = compile ++ test

}
