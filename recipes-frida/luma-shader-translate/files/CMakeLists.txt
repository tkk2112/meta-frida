# SPDX-License-Identifier: MIT

cmake_minimum_required(VERSION 3.18)
project(luma-shader-translate VERSION ${LUMA_VERSION} LANGUAGES C CXX)

include(GNUInstallDirs)

# Glslang's CMake export includes a CLI that is outside the SDK recipe sysroot.
find_path(GLSLANG_INCLUDE_DIR glslang/Include/glslang_c_interface.h REQUIRED)
find_library(GLSLANG_LIBRARY glslang REQUIRED)
find_library(GLSLANG_SPIRV_LIBRARY SPIRV REQUIRED)
find_library(GLSLANG_LIMITS_LIBRARY glslang-default-resource-limits REQUIRED)
foreach(component IN ITEMS core glsl hlsl msl cpp reflect c)
    find_package(spirv_cross_${component} CONFIG REQUIRED)
endforeach()

set(luma_shader_source luma/Sources/CShaderTranslate)
add_library(luma-shader-translate SHARED ${luma_shader_source}/translate.c)
set_target_properties(luma-shader-translate PROPERTIES
    LINKER_LANGUAGE CXX
    VERSION ${PROJECT_VERSION}
    SOVERSION ${PROJECT_VERSION_MAJOR}
    INSTALL_NAME_DIR "@rpath"
)
target_include_directories(luma-shader-translate PRIVATE ${GLSLANG_INCLUDE_DIR})
target_link_libraries(luma-shader-translate PRIVATE
    ${GLSLANG_SPIRV_LIBRARY}
    ${GLSLANG_LIBRARY}
    ${GLSLANG_LIMITS_LIBRARY}
    spirv-cross-c
)

install(TARGETS luma-shader-translate LIBRARY DESTINATION ${CMAKE_INSTALL_LIBDIR})
install(FILES ${luma_shader_source}/include/CShaderTranslate.h
    DESTINATION ${CMAKE_INSTALL_INCLUDEDIR}/luma-shader-translate
)
configure_file(luma-shader-translate.pc.in luma-shader-translate.pc @ONLY)
install(FILES ${CMAKE_CURRENT_BINARY_DIR}/luma-shader-translate.pc
    DESTINATION ${CMAKE_INSTALL_LIBDIR}/pkgconfig
)
