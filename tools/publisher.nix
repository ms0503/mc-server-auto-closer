{
  awscli2,
  gh,
  uutils-sed,
  writeShellApplication,
}:
writeShellApplication {
  name = "publish";
  runtimeInputs = [
    awscli2
    gh
    uutils-sed
  ];
  text = builtins.readFile ./publisher.sh;
}
