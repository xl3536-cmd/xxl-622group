import os
import re

BACKEND_CODE_DIR_PATH = "backend/src/main/java/com/videogamedb/app"
SECURITY_DIR = "backend/src/main/java/com/videogamedb/app/security"
CONFIG_DIR = "backend/src/main/java/com/videogamedb/app/config"
CONTROLLERS_DIR = "backend/src/main/java/com/videogamedb/app/controllers"
EXCEPTIONS_DIR = "backend/src/main/java/com/videogamedb/app/exceptions"
MODELS_DIR = "backend/src/main/java/com/videogamedb/app/models"
PAYLOAD_DIR = "backend/src/main/java/com/videogamedb/app/payload"
REPOSITORIES_DIR = "backend/src/main/java/com/videogamedb/app/repositories"
SECURITY_DIR = "backend/src/main/java/com/videogamedb/app/security"
SERVICES_DIR = "backend/src/main/java/com/videogamedb/app/services"
UTIL_DIR = "backend/src/main/java/com/videogamedb/app/util"

DATABSE_CODE_DIR_PATH = "database"


def save_files_contents(output_file: str, paths: list[str]):
    """
    Reads contents of files and all files in given directories, writes names and contents to an output file.
    Skips Java import statements.
    """
    with open(output_file, "w", encoding="utf-8") as out_f:
        for path in paths:
            if not os.path.exists(path):
                print(f"⚠️ Path not found: {path}")
                continue

            # Helper to process a single file
            def process_file(file_path):
                try:
                    with open(file_path, "r", encoding="utf-8") as f:
                        lines = f.readlines()

                    filtered_lines = []
                    in_block_comment = False
                    in_getter_setter = False
                    getter_setter_pattern = re.compile(
                        r"^\s*public\s+[\w<>\[\]]+\s+(get|set)\w+\s*\(.*\)\s*\{?"
                    )

                    for line in lines:
                        stripped = line.strip()

                        # # Handle block comments
                        # if in_block_comment:
                        #     if "*/" in stripped:
                        #         in_block_comment = False
                        #     continue
                        # elif stripped.startswith("/*"):
                        #     in_block_comment = True
                        #     continue

                        # # Skip single-line comments
                        # if stripped.startswith("//"):
                        #     continue

                        # # Skip import statements
                        # if stripped.startswith("import "):
                        #     continue

                        # # Detect getters/setters
                        # if getter_setter_pattern.match(stripped):
                        #     if not in_getter_setter:
                        #         filtered_lines.append(
                        #             "// Assume Java getters and setters here\n"
                        #         )
                        #         in_getter_setter = True
                        #     # Skip all lines until closing brace of method
                        #     if "}" in stripped:
                        #         in_getter_setter = False
                        #     continue

                        # if in_getter_setter:
                        #     if "}" in stripped:
                        #         in_getter_setter = False
                        #     continue

                        # Keep everything else
                        filtered_lines.append(line)

                    out_f.write(f"--- {file_path} ---\n")
                    out_f.write("".join(filtered_lines) + "\n\n")
                except Exception as e:
                    print(f"⚠️ Failed to read file {file_path}: {e}")

            # If it's a file, process it
            if os.path.isfile(path):
                process_file(path)

            # If it's a directory, process all files recursively
            elif os.path.isdir(path):
                for root, _, files in os.walk(path):
                    for filename in files:
                        file_path = os.path.join(root, filename)
                        process_file(file_path)

    print(f"✅ All file contents saved to {output_file}")


# paths = [
#     CONFIG_DIR,
#     CONTROLLERS_DIR + "/AuthController.java",
#     CONTROLLERS_DIR + "/UserController.java",
#     MODELS_DIR + "/User.java",
#     PAYLOAD_DIR,
#     REPOSITORIES_DIR + "/UserRepository.java",
#     SECURITY_DIR,
#     SERVICES_DIR + "/UserService.java",
# ]

paths = ["video-game-cli/src/main/java/com/videogamedb/cli"]

save_files_contents("sall_code_output.txt", paths)

paths = [CONTROLLERS_DIR]

save_files_contents("controllers_oput.txt", paths)
