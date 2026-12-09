{
  curl,
  gnugrep,
  jq,
  temurin-bin-17,
  temurin-bin-21,
  temurin-bin-25,
  temurin-bin-8,
  writeShellApplication,
}:
writeShellApplication {
  name = "run-test";
  runtimeEnv = {
    JAVA17_HOME = temurin-bin-17;
    JAVA21_HOME = temurin-bin-21;
    JAVA25_HOME = temurin-bin-25;
    JAVA8_HOME = temurin-bin-8;
  };
  runtimeInputs = [
    curl
    gnugrep
    jq
  ];
  text = builtins.readFile ./tester.sh;
}
