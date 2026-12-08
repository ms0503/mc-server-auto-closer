{
  bashNonInteractive,
  curl,
  gnugrep,
  jq,
  lib,
  temurin-bin-17,
  temurin-bin-21,
  temurin-bin-25,
  temurin-bin-8,
  writeScriptBin,
}:
let
  substituteVars =
    builtins.replaceStrings [
      "@bash@"
      "@curl@"
      "@grep@"
      "@jq@"
      "@java17@"
      "@java21@"
      "@java25@"
      "@java8@"
    ]
    <| builtins.map lib.getExe
    <| [
      bashNonInteractive
      curl
      gnugrep
      jq
      temurin-bin-17
      temurin-bin-21
      temurin-bin-25
      temurin-bin-8
    ];
in
./tester.sh
|> builtins.readFile
|> substituteVars
|> writeScriptBin "run-test"
# vim: et sw=2
