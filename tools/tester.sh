#!/usr/bin/env bash
set -euo pipefail

: "${JAVA17_HOME:=/usr/lib/jvm/java-17-openjdk}"
: "${JAVA21_HOME:=/usr/lib/jvm/java-21-openjdk}"
: "${JAVA25_HOME:=/usr/lib/jvm/java-25-openjdk}"
: "${JAVA8_HOME:=/usr/lib/jvm/java-8-openjdk}"

_help() {
    printf "Usage: %s <MC_VER> <LOADER> <LOADER_VER> [<API_VER>] [<ARCHITECTURY_VER>] <MCSAC_VER> <MCSAC_PLATFORM>\n" "$(basename "$0")"
    printf "\n"
    printf "Arguments:\n"
    printf "	MC_VER	Minecraft version\n"
    printf "	LOADER	Mod loader (possible: fabric, forge, neoforge)\n"
    printf "	LOADER_VER	Mod loader version\n"
    printf "	API_VER	(Fabric-like loader only) API mod version\n"
    printf "	ARCHITECTURY_VER	(1.16.5 or later only) Architectury version\n"
    printf "	MCSAC_VER	MCSAC version\n"
    printf "	MCSAC_PLATFORM	Platform of MCSAC\n"
}

_get_mod_download_url() {
    local project
    local ver
    local url
    project=$1
    ver=$2
    if [[ ! -f /tmp/modrinth-$project-$ver.json ]]; then
        curl -fsSL "https://api.modrinth.com/v2/project/$project/version/$ver" >"/tmp/modrinth-$project-$ver.json"
    fi
    url=$(<"/tmp/modrinth-$project-$ver.json" jq -r '((.files[] | select(.primary)) // .files[0]).url')
    printf "%s" "$url"
}

_get_mod_filename() {
    local project
    local ver
    local name
    project=$1
    ver=$2
    if [[ ! -f /tmp/modrinth-$project-$ver.json ]]; then
        curl -fsSL "https://api.modrinth.com/v2/project/$project/version/$ver" >"/tmp/modrinth-$project-$ver.json"
    fi
    name=$(<"/tmp/modrinth-$project-$ver.json" jq -r '((.files[] | select(.primary)) // .files[0]).filename')
    printf "%s" "$name"
}

_get_mod_name() {
    local project
    local name
    project=$1
    if [[ ! -f /tmp/modrinth-$project.json ]]; then
        curl -fsSL "https://api.modrinth.com/v2/project/$project" >"/tmp/modrinth-$project.json"
    fi
    name=$(<"/tmp/modrinth-$project.json" jq -r .title)
    printf "%s" "$name"
}

_get_mod() {
    local loader
    local project
    local ver
    local orig_filename
    local cache_filename
    local name
    local url
    loader=$1
    project=$2
    ver=$3
    orig_filename=$(_get_mod_filename "$project" "$ver")
    cache_filename=$project-$ver-$loader.jar
    name=$(_get_mod_name "$project")
    if [[ -f /tmp/$cache_filename ]]; then
        printf "==== Copy cached %s\n" "$name"
        cp "/tmp/$cache_filename" "$orig_filename"
    else
        printf "==== Download %s\n" "$name"
        url=$(_get_mod_download_url "$project" "$ver")
        curl -fsSLo "$orig_filename" "$url"
        cp "$orig_filename" "/tmp/$cache_filename"
    fi
}

_get_java_version() {
    local release
    local major
    local minor
    release=$1
    major=$2
    minor=$3
    if [[ $release = 1 ]]; then
        if [[ $major -le 16 ]]; then
            printf 8
        elif [[ (17 -le $major && $major -le 19) || ($major = 20 && $minor -le 4) ]]; then
            printf 17
        elif [[ ($major = 20 && 5 -le $minor) || 21 -le $major ]]; then
            printf 21
        fi
    elif [[ 26 -le $release ]]; then
        printf 25
    else
        return 1
    fi
}

_get_java_executable() {
    local ver
    ver=$1
    case "$ver" in
    8)
        printf "%s" "$JAVA8_HOME/bin/java"
        ;;
    17)
        printf "%s" "$JAVA17_HOME/bin/java"
        ;;
    21)
        printf "%s" "$JAVA21_HOME/bin/java"
        ;;
    25)
        printf "%s" "$JAVA25_HOME/bin/java"
        ;;
    *)
        return 1
        ;;
    esac
}

_create_jvm_args_common() {
    printf -- "-Dstderr.encoding=UTF-8\n"
    printf -- "-Dstdout.encoding=UTF-8\n"
    printf -- "-Xmx2G\n"
    printf -- "-Xmx2G\n"
    printf -- "-server\n"
}

_create_jvm_args_java8() {
    printf -- "-XX:+ParallelRefProcEnabled\n"
    printf -- "-XX:+UnlockExperimentalVMOptions\n"
    printf -- "-XX:+UseG1GC\n"
    printf -- "-XX:G1MaxNewSizePercent=40\n"
    printf -- "-XX:G1NewSizePercent=20\n"
    printf -- "-XX:G1ReservePercent=20\n"
    printf -- "-XX:InitiatingHeapOccupancyPercent=15\n"
    printf -- "-XX:MaxGCPauseMillis=100\n"
}

_create_jvm_args_java17() {
    printf -- "-XX:+UseZGC\n"
}

_create_jvm_args_java21() {
    printf -- "-XX:+UseZGC\n"
    printf -- "-XX:+ZGenerational\n"
}

_create_jvm_args_java25() {
    printf -- "-XX:+UseZGC\n"
}

_create_jvm_args() {
    local mc_ver_release
    local mc_ver_major
    local mc_ver_minor
    local java_ver
    mc_ver_release=$1
    mc_ver_major=$2
    mc_ver_minor=$3
    java_ver=$(_get_java_version "$mc_ver_release" "$mc_ver_major" "$mc_ver_minor")
    _create_jvm_args_common
    "_create_jvm_args_java$java_ver"
    if [[ $mc_ver_release = 1 ]]; then
        if [[ 7 -le $mc_ver_major && $mc_ver_major -le 11 ]]; then
            curl -fsSLOJ https://launcher.mojang.com/v1/objects/4bb89a97a66f350bc9f73b3ca8509632682aea2e/log4j2_17-111.xml
            printf -- "-Dlog4j.configurationFile=log4j2_17-111.xml"
        fi
        if [[ 12 -le $mc_ver_major && $mc_ver_major -le 16 ]]; then
            curl -fsSLOJ https://launcher.mojang.com/v1/objects/02937d122c86ce73319ef9975b58896fc1b491d1/log4j2_112-116.xml
            printf -- "-Dlog4j.configurationFile=log4j2_112-116.xml"
        fi
        if [[ $mc_ver_major = 17 || ($mc_ver_major = 18 && -z $mc_ver_minor) ]]; then
            printf -- "-Dlog4j2.formatMsgNoLookups=true"
        fi
    fi
}

_run_and_exit_server() {
    local mc_ver_release
    local mc_ver_major
    local mc_ver_minor
    local server_pid
    local server_stdin
    local server_stdout
    mc_ver_release=$1
    mc_ver_major=$2
    mc_ver_minor=$3
    shift 3
    # Workaround for MC-305939, fixed in 26.4
    if [[ ($mc_ver_release = 1 && $mc_ver_major = 21 && $mc_ver_minor = 11) || ($mc_ver_release = 26 && $mc_ver_major -lt 4) ]]; then
        coproc SERVER { ./run.sh "$@"; }
        # shellcheck disable=SC2153
        server_pid=$SERVER_PID
        server_stdin=${SERVER[1]}
        server_stdout=${SERVER[0]}
        while IFS= read -r line <&"$server_stdout"; do
            echo "$line"
            if [[ $line = *"Done"*"help"* ]]; then
                break
            fi
        done
        echo stop >&"$server_stdin"
        wait "$server_pid"
    else
        ./run.sh "$@" <<<stop
    fi
}

_setup_fabric_server() {
    local mc_ver_release
    local mc_ver_major
    local mc_ver_minor
    local loader_ver
    local java_ver
    local mc_ver
    local jvm_args
    mc_ver_release=$1
    mc_ver_major=$2
    mc_ver_minor=$3
    loader_ver=$4
    java_ver=$(_get_java_version "$mc_ver_release" "$mc_ver_major" "$mc_ver_minor")
    mc_ver=$mc_ver_release.$mc_ver_major${mc_ver_minor:+".$mc_ver_minor"}
    if [[ $java_ver -lt 9 ]]; then
        # shellcheck disable=SC2016
        jvm_args='$(grep -v '\''^\s*\(#\|$\)'\'' user_jvm_args.txt)'
    else
        jvm_args=@user_jvm_args.txt
    fi
    curl -fsSLOJ "https://meta.fabricmc.net/v2/versions/loader/$mc_ver/$loader_ver/1.1.2/server/jar"
    printf "eula=true\n" >eula.txt
    {
        printf "#!/usr/bin/env bash\n"
        printf "set -euo pipefail\n"
        printf "\"%s\" %s -jar \"fabric-server-mc.%s-loader.%s-launcher.1.1.2.jar\" \"\$@\"\n" "$(_get_java_executable "$java_ver")" "$jvm_args" "$mc_ver" "$loader_ver"
    } >run.sh
    chmod a+x run.sh
    _create_jvm_args "$mc_ver_release" "$mc_ver_major" "$mc_ver_minor" >user_jvm_args.txt
    _run_and_exit_server "$mc_ver_release" "$mc_ver_major" "$mc_ver_minor" nogui
}

_setup_forge_server() {
    local mc_ver_release
    local mc_ver_major
    local mc_ver_minor
    local loader_ver
    local java_ver
    local mc_ver
    local jvm_args
    local server_file
    mc_ver_release=$1
    mc_ver_major=$2
    mc_ver_minor=$3
    loader_ver=$4
    java_ver=$(_get_java_version "$mc_ver_release" "$mc_ver_major" "$mc_ver_minor")
    mc_ver=$mc_ver_release.$mc_ver_major${mc_ver_minor:+".$mc_ver_minor"}
    if [[ $java_ver -lt 9 ]]; then
        # shellcheck disable=SC2016
        jvm_args='$(grep -v '\''^\s*\(#\|$\)'\'' user_jvm_args.txt)'
    else
        jvm_args=@user_jvm_args.txt
    fi
    curl -fsSLOJ "https://maven.minecraftforge.net/net/minecraftforge/forge/$mc_ver-$loader_ver/forge-$mc_ver-$loader_ver-installer.jar"
    "$JAVA25_HOME/bin/java" -jar "forge-$mc_ver-$loader_ver-installer.jar" --installServer .
    printf "eula=true\n" >eula.txt
    if [[ -f run.sh ]]; then
        if [[ -n ${JAVA_HOME:-} ]]; then
            sed -i 's;^java;'"$(_get_java_executable "$java_ver")"';' run.sh
        fi
    else
        if [[ -f forge-$mc_ver-$loader_ver-shim.jar ]]; then
            server_file=forge-$mc_ver-$loader_ver-shim.jar
        elif [[ -f forge-$mc_ver-$loader_ver-universal.jar ]]; then
            server_file=forge-$mc_ver-$loader_ver-universal.jar
        else
            server_file=forge-$mc_ver-$loader_ver.jar
        fi
        {
            printf "#!/usr/bin/env bash\n"
            printf "set -euo pipefail\n"
            printf "\"%s\" %s -jar \"%s\" \"\$@\"\n" "$(_get_java_executable "$java_ver")" "$jvm_args" "$server_file"
        } >run.sh
        chmod a+x run.sh
    fi
    _create_jvm_args "$mc_ver_release" "$mc_ver_major" "$mc_ver_minor" >user_jvm_args.txt
    _run_and_exit_server "$mc_ver_release" "$mc_ver_major" "$mc_ver_minor" nogui
}

_setup_neoforge_server() {
    local mc_ver_release
    local mc_ver_major
    local mc_ver_minor
    local loader_ver
    local java_ver
    mc_ver_release=$1
    mc_ver_major=$2
    mc_ver_minor=$3
    loader_ver=$4
    java_ver=$(_get_java_version "$mc_ver_release" "$mc_ver_major" "$mc_ver_minor")
    curl -fsSLOJ "https://maven.neoforged.net/releases/net/neoforged/neoforge/$loader_ver/neoforge-$loader_ver-installer.jar"
    "$JAVA25_HOME/bin/java" -jar "neoforge-$loader_ver-installer.jar" --installServer .
    printf "eula=true\n" >eula.txt
    if [[ -n ${JAVA_HOME:-} ]]; then
        sed -i 's;^java;'"$(_get_java_executable "$java_ver")"';' run.sh
    fi
    _create_jvm_args "$mc_ver_release" "$mc_ver_major" "$mc_ver_minor" >user_jvm_args.txt
    _run_and_exit_server "$mc_ver_release" "$mc_ver_major" "$mc_ver_minor" nogui
}

_setup_quilt_server() {
    local mc_ver_release
    local mc_ver_major
    local mc_ver_minor
    local loader_ver
    local java_ver
    local mc_ver
    local jvm_args
    mc_ver_release=$1
    mc_ver_major=$2
    mc_ver_minor=$3
    loader_ver=$4
    java_ver=$(_get_java_version "$mc_ver_release" "$mc_ver_major" "$mc_ver_minor")
    mc_ver=$mc_ver_release.$mc_ver_major${mc_ver_minor:+".$mc_ver_minor"}
    if [[ $java_ver -lt 9 ]]; then
        # shellcheck disable=SC2016
        jvm_args='$(grep -v '\''^\s*\(#\|$\)'\'' user_jvm_args.txt)'
    else
        jvm_args=@user_jvm_args.txt
    fi
    curl -fsSLOJ "https://quiltmc.org/api/v1/download-latest-installer/java-universal"
    # --create-scripts option does not work
    "$JAVA25_HOME/bin/java" -jar quilt-installer-*.jar install server "$mc_ver" "$loader_ver" --download-server --install-dir=.
    printf "eula=true\n" >eula.txt
    {
        printf "#!/usr/bin/env bash\n"
        printf "set -euo pipefail\n"
        printf "\"%s\" %s -jar quilt-server-launch.jar \"\$@\"\n" "$(_get_java_executable "$java_ver")" "$jvm_args"
    } >run.sh
    chmod a+x run.sh
    _create_jvm_args "$mc_ver_release" "$mc_ver_major" "$mc_ver_minor" >user_jvm_args.txt
    _run_and_exit_server "$mc_ver_release" "$mc_ver_major" "$mc_ver_minor" nogui
}

if [[ $# -lt 5 || 7 -lt $# ]]; then
    _help
    exit 1
fi

mc_ver=$1
IFS=. read -ra mc_ver_arr <<<"$mc_ver"
loader=$2
loader_ver=$3
if [[ $loader = "fabric" || $loader = "quilt" ]]; then
    api_ver=$4
    shift
fi
if [[ (${mc_ver_arr[0]} = 1 && (${mc_ver_arr[1]} = 16 && ${mc_ver_arr[2]:-} = 5) || (${mc_ver_arr[1]} = 17 && ${mc_ver_arr[2]:-} = 1) || 18 -le ${mc_ver_arr[1]}) || 26 -le ${mc_ver_arr[0]} ]]; then
    architectury_ver=$4
    shift
fi
mcsac_ver=$4
mcsac_platform=$5
mcsac_dir=$PWD
cache_dir=/tmp/mcsac-test-$mc_ver$loader$loader_ver
work_dir=$(mktemp -d)
trap -- "trap - EXIT; printf 'Work directory: %s\n' '$work_dir'; exit 1" ERR
trap -- "rm -rf '$work_dir'" EXIT

cd "$work_dir"
if [[ -d $cache_dir ]]; then
    printf "== Copy cached server\n"
    cp -a "$cache_dir"/. ./
else
    printf "== Setup server\n"
    "_setup_${loader}_server" "${mc_ver_arr[0]}" "${mc_ver_arr[1]}" "${mc_ver_arr[2]:-}" "$loader_ver"
    mkdir "$cache_dir"
    cp -a ./. "$cache_dir/"
fi
printf "== Install mods\n"
mkdir -p mods
pushd mods >/dev/null
if [[ $loader = fabric ]]; then
    _get_mod fabric fabric-api "$api_ver"
fi
if [[ $loader = quilt ]]; then
    if ! _get_mod quilt qsl "$api_ver"; then
        printf "====== %s for specified version is not found\n" "$(_get_mod_name qsl)"
        printf "====== Fallback to %s\n" "$(_get_mod_name fabric-api)"
        _get_mod quilt fabric-api "$api_ver"
    fi
fi
if [[ -n ${architectury_ver:-} ]]; then
    _get_mod "$loader" architectury-api "$architectury_ver"
fi
printf "==== Copy MCSAC\n"
if [[ ${mc_ver_arr[0]} = 1 ]]; then
    if [[ ${mc_ver_arr[1]} -lt 16 || (${mc_ver_arr[1]} = 16 && ${mc_ver_arr[2]} -lt 5) ]]; then
        cp "$mcsac_dir/platforms/$mcsac_platform/build/libs/MCServerAutoCloser-$mcsac_ver.jar" .
    else
        if [[ $loader = quilt ]]; then
            cp "$mcsac_dir/platforms/$mcsac_platform/fabric/build/libs/MCServerAutoCloser-fabric-$mcsac_ver.jar" .
        else
            cp "$mcsac_dir/platforms/$mcsac_platform/$loader/build/libs/MCServerAutoCloser-$loader-$mcsac_ver.jar" .
        fi
    fi
else
    cp "$mcsac_dir/platforms/$mcsac_platform/build/libs/MCServerAutoCloser-$mcsac_ver.jar" .
fi
popd >/dev/null
printf "== Launch server\n"
./run.sh nogui
