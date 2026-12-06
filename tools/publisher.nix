{
  bashNonInteractive,
  lib,
  writeScriptBin,
}:
let
  substituteVars = builtins.replaceStrings [ "@bash@" ] [ (lib.getExe bashNonInteractive) ];
in
./publisher.sh
|> builtins.readFile
|> substituteVars
|> writeScriptBin "publish"
# vim: et sw=2
