// port-lint: source shared/windef.rs
package io.github.kotlinmania.winapi.shared.windef

import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.winapi.internal.structTypeLayout
import io.github.kotlinmania.winapi.internal.zeroedStruct
import io.github.kotlinmania.winapi.shared.minwindef.DWORD
import io.github.kotlinmania.winapi.shared.minwindef.HFILE
import io.github.kotlinmania.winapi.shared.minwindef.WORD
import io.github.kotlinmania.winapi.shared.ntdef.LONG
import io.github.kotlinmania.winapi.shared.ntdef.SHORT

// Basic Windows Type Definitions for windef partition.

sealed class HWND__
typealias HWND = ULong

sealed class HHOOK__
typealias HHOOK = ULong

typealias HGDIOBJ = ULong

sealed class HACCEL__
typealias HACCEL = ULong

sealed class HBITMAP__
typealias HBITMAP = ULong

sealed class HBRUSH__
typealias HBRUSH = ULong

sealed class HCOLORSPACE__
typealias HCOLORSPACE = ULong

sealed class HDC__
typealias HDC = ULong

sealed class HGLRC__
typealias HGLRC = ULong

sealed class HDESK__
typealias HDESK = ULong

sealed class HENHMETAFILE__
typealias HENHMETAFILE = ULong

sealed class HFONT__
typealias HFONT = ULong

sealed class HICON__
typealias HICON = ULong

sealed class HMENU__
typealias HMENU = ULong

sealed class HPALETTE__
typealias HPALETTE = ULong

sealed class HPEN__
typealias HPEN = ULong

sealed class HWINEVENTHOOK__
typealias HWINEVENTHOOK = ULong

sealed class HMONITOR__
typealias HMONITOR = ULong

sealed class HUMPD__
typealias HUMPD = ULong

typealias HCURSOR = HICON
typealias COLORREF = DWORD
typealias LPCOLORREF = ULong

const val HFILE_ERROR: HFILE = -1

data class RECT(
    val left: LONG,
    val top: LONG,
    val right: LONG,
    val bottom: LONG,
) {
    companion object {
        val TYPE_LAYOUT: TypeLayout<RECT> =
            structTypeLayout(
                sizeBytes = 16L,
                alignBytes = 4L,
                readNativeFn = { addr ->
                    RECT(
                        left = PrimitiveLayouts.I32.readNative(addr),
                        top = PrimitiveLayouts.I32.readNative(addr + 4L),
                        right = PrimitiveLayouts.I32.readNative(addr + 8L),
                        bottom = PrimitiveLayouts.I32.readNative(addr + 12L),
                    )
                },
                writeNativeFn = { addr, value ->
                    PrimitiveLayouts.I32.writeNative(addr, value.left)
                    PrimitiveLayouts.I32.writeNative(addr + 4L, value.top)
                    PrimitiveLayouts.I32.writeNative(addr + 8L, value.right)
                    PrimitiveLayouts.I32.writeNative(addr + 12L, value.bottom)
                },
                readBytesFn = { buf, offset ->
                    RECT(
                        left = PrimitiveLayouts.I32.readBytes(buf, offset),
                        top = PrimitiveLayouts.I32.readBytes(buf, offset + 4),
                        right = PrimitiveLayouts.I32.readBytes(buf, offset + 8),
                        bottom = PrimitiveLayouts.I32.readBytes(buf, offset + 12),
                    )
                },
                writeBytesFn = { buf, offset, value ->
                    PrimitiveLayouts.I32.writeBytes(buf, offset, value.left)
                    PrimitiveLayouts.I32.writeBytes(buf, offset + 4, value.top)
                    PrimitiveLayouts.I32.writeBytes(buf, offset + 8, value.right)
                    PrimitiveLayouts.I32.writeBytes(buf, offset + 12, value.bottom)
                },
            )

        val DEFAULT: RECT
            get() = zeroedStruct(TYPE_LAYOUT)
    }
}

typealias PRECT = ULong
typealias NPRECT = ULong
typealias LPRECT = ULong
typealias LPCRECT = ULong

data class RECTL(
    val left: LONG,
    val top: LONG,
    val right: LONG,
    val bottom: LONG,
)

typealias PRECTL = ULong
typealias LPRECTL = ULong
typealias LPCRECTL = ULong

data class POINT(
    val x: LONG,
    val y: LONG,
) {
    companion object {
        val TYPE_LAYOUT: TypeLayout<POINT> =
            structTypeLayout(
                sizeBytes = 8L,
                alignBytes = 4L,
                readNativeFn = { addr ->
                    POINT(
                        x = PrimitiveLayouts.I32.readNative(addr),
                        y = PrimitiveLayouts.I32.readNative(addr + 4L),
                    )
                },
                writeNativeFn = { addr, value ->
                    PrimitiveLayouts.I32.writeNative(addr, value.x)
                    PrimitiveLayouts.I32.writeNative(addr + 4L, value.y)
                },
                readBytesFn = { buf, offset ->
                    POINT(
                        x = PrimitiveLayouts.I32.readBytes(buf, offset),
                        y = PrimitiveLayouts.I32.readBytes(buf, offset + 4),
                    )
                },
                writeBytesFn = { buf, offset, value ->
                    PrimitiveLayouts.I32.writeBytes(buf, offset, value.x)
                    PrimitiveLayouts.I32.writeBytes(buf, offset + 4, value.y)
                },
            )

        val DEFAULT: POINT
            get() = zeroedStruct(TYPE_LAYOUT)
    }
}

typealias PPOINT = ULong
typealias NPPOINT = ULong
typealias LPPOINT = ULong

data class POINTL(
    val x: LONG,
    val y: LONG,
)

typealias PPOINTL = ULong

data class SIZE(
    val cx: LONG,
    val cy: LONG,
) {
    companion object {
        val TYPE_LAYOUT: TypeLayout<SIZE> =
            structTypeLayout(
                sizeBytes = 8L,
                alignBytes = 4L,
                readNativeFn = { addr ->
                    SIZE(
                        cx = PrimitiveLayouts.I32.readNative(addr),
                        cy = PrimitiveLayouts.I32.readNative(addr + 4L),
                    )
                },
                writeNativeFn = { addr, value ->
                    PrimitiveLayouts.I32.writeNative(addr, value.cx)
                    PrimitiveLayouts.I32.writeNative(addr + 4L, value.cy)
                },
                readBytesFn = { buf, offset ->
                    SIZE(
                        cx = PrimitiveLayouts.I32.readBytes(buf, offset),
                        cy = PrimitiveLayouts.I32.readBytes(buf, offset + 4),
                    )
                },
                writeBytesFn = { buf, offset, value ->
                    PrimitiveLayouts.I32.writeBytes(buf, offset, value.cx)
                    PrimitiveLayouts.I32.writeBytes(buf, offset + 4, value.cy)
                },
            )

        val DEFAULT: SIZE
            get() = zeroedStruct(TYPE_LAYOUT)
    }
}

typealias PSIZE = ULong
typealias LPSIZE = ULong
typealias SIZEL = SIZE
typealias PSIZEL = ULong
typealias LPSIZEL = ULong

data class POINTS(
    val x: SHORT,
    val y: SHORT,
) {
    companion object {
        val TYPE_LAYOUT: TypeLayout<POINTS> =
            structTypeLayout(
                sizeBytes = 4L,
                alignBytes = 2L,
                readNativeFn = { addr ->
                    POINTS(
                        x = PrimitiveLayouts.I16.readNative(addr),
                        y = PrimitiveLayouts.I16.readNative(addr + 2L),
                    )
                },
                writeNativeFn = { addr, value ->
                    PrimitiveLayouts.I16.writeNative(addr, value.x)
                    PrimitiveLayouts.I16.writeNative(addr + 2L, value.y)
                },
                readBytesFn = { buf, offset ->
                    POINTS(
                        x = PrimitiveLayouts.I16.readBytes(buf, offset),
                        y = PrimitiveLayouts.I16.readBytes(buf, offset + 2),
                    )
                },
                writeBytesFn = { buf, offset, value ->
                    PrimitiveLayouts.I16.writeBytes(buf, offset, value.x)
                    PrimitiveLayouts.I16.writeBytes(buf, offset + 2, value.y)
                },
            )

        val DEFAULT: POINTS
            get() = zeroedStruct(TYPE_LAYOUT)
    }
}

typealias PPOINTS = ULong
typealias LPPOINTS = ULong

const val DM_UPDATE: WORD = 1u
const val DM_COPY: WORD = 2u
const val DM_PROMPT: WORD = 4u
const val DM_MODIFY: WORD = 8u
const val DM_IN_BUFFER: WORD = DM_MODIFY
const val DM_IN_PROMPT: WORD = DM_PROMPT
const val DM_OUT_BUFFER: WORD = DM_COPY
const val DM_OUT_DEFAULT: WORD = DM_UPDATE

const val DC_FIELDS: DWORD = 1u
const val DC_PAPERS: DWORD = 2u
const val DC_PAPERSIZE: DWORD = 3u
const val DC_MINEXTENT: DWORD = 4u
const val DC_MAXEXTENT: DWORD = 5u
const val DC_BINS: DWORD = 6u
const val DC_DUPLEX: DWORD = 7u
const val DC_SIZE: DWORD = 8u
const val DC_EXTRA: DWORD = 9u
const val DC_VERSION: DWORD = 10u
const val DC_DRIVER: DWORD = 11u
const val DC_BINNAMES: DWORD = 12u
const val DC_ENUMRESOLUTIONS: DWORD = 13u
const val DC_FILEDEPENDENCIES: DWORD = 14u
const val DC_TRUETYPE: DWORD = 15u
const val DC_PAPERNAMES: DWORD = 16u
const val DC_ORIENTATION: DWORD = 17u
const val DC_COPIES: DWORD = 18u

sealed class DPI_AWARENESS_CONTEXT__
typealias DPI_AWARENESS_CONTEXT = Long

enum class DPI_AWARENESS(
    val value: UInt,
) {
    DPI_AWARENESS_INVALID(0xFFFFFFFFu),
    DPI_AWARENESS_UNAWARE(0u),
    DPI_AWARENESS_SYSTEM_AWARE(1u),
    DPI_AWARENESS_PER_MONITOR_AWARE(2u),
}

const val DPI_AWARENESS_CONTEXT_UNAWARE: DPI_AWARENESS_CONTEXT = -1L
const val DPI_AWARENESS_CONTEXT_SYSTEM_AWARE: DPI_AWARENESS_CONTEXT = -2L
const val DPI_AWARENESS_CONTEXT_PER_MONITOR_AWARE: DPI_AWARENESS_CONTEXT = -3L
const val DPI_AWARENESS_CONTEXT_PER_MONITOR_AWARE_V2: DPI_AWARENESS_CONTEXT = -4L
const val DPI_AWARENESS_CONTEXT_UNAWARE_GDISCALED: DPI_AWARENESS_CONTEXT = -5L

enum class DPI_HOSTING_BEHAVIOR(
    val value: UInt,
) {
    DPI_HOSTING_BEHAVIOR_INVALID(0xFFFFFFFFu),
    DPI_HOSTING_BEHAVIOR_DEFAULT(0u),
    DPI_HOSTING_BEHAVIOR_MIXED(1u),
}
