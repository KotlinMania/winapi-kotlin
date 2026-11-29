// port-lint: source um/timezoneapi.rs
package io.github.kotlinmania.winapi.um.timezoneapi

import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.winapi.internal.structTypeLayout
import io.github.kotlinmania.winapi.internal.zeroedStruct
import io.github.kotlinmania.winapi.shared.minwindef.DWORD
import io.github.kotlinmania.winapi.shared.ntdef.LONG
import io.github.kotlinmania.winapi.um.minwinbase.SYSTEMTIME
import io.github.kotlinmania.winapi.um.winnt.BOOLEAN

public const val TIME_ZONE_ID_INVALID: DWORD = 0xFFFFFFFFu

public class TIME_ZONE_INFORMATION(
    public var Bias: LONG = 0,
    public var StandardName: UShortArray = UShortArray(32),
    public var StandardDate: SYSTEMTIME = SYSTEMTIME(),
    public var StandardBias: LONG = 0,
    public var DaylightName: UShortArray = UShortArray(32),
    public var DaylightDate: SYSTEMTIME = SYSTEMTIME(),
    public var DaylightBias: LONG = 0,
) {
    public companion object {
        public val TYPE_LAYOUT: TypeLayout<TIME_ZONE_INFORMATION> =
            structTypeLayout(
                sizeBytes = 172L,
                alignBytes = 4L,
                readNativeFn = { addr ->
                    TIME_ZONE_INFORMATION(
                        Bias = PrimitiveLayouts.I32.readNative(addr),
                        StandardName = PrimitiveArrayLayouts.uShortArray(32).readNative(addr + 4L),
                        StandardDate = SYSTEMTIME.TYPE_LAYOUT.readNative(addr + 68L),
                        StandardBias = PrimitiveLayouts.I32.readNative(addr + 84L),
                        DaylightName = PrimitiveArrayLayouts.uShortArray(32).readNative(addr + 88L),
                        DaylightDate = SYSTEMTIME.TYPE_LAYOUT.readNative(addr + 152L),
                        DaylightBias = PrimitiveLayouts.I32.readNative(addr + 168L),
                    )
                },
                writeNativeFn = { addr, value ->
                    PrimitiveLayouts.I32.writeNative(addr, value.Bias)
                    PrimitiveArrayLayouts.uShortArray(32).writeNative(addr + 4L, value.StandardName)
                    SYSTEMTIME.TYPE_LAYOUT.writeNative(addr + 68L, value.StandardDate)
                    PrimitiveLayouts.I32.writeNative(addr + 84L, value.StandardBias)
                    PrimitiveArrayLayouts.uShortArray(32).writeNative(addr + 88L, value.DaylightName)
                    SYSTEMTIME.TYPE_LAYOUT.writeNative(addr + 152L, value.DaylightDate)
                    PrimitiveLayouts.I32.writeNative(addr + 168L, value.DaylightBias)
                },
                readBytesFn = { buf, offset ->
                    TIME_ZONE_INFORMATION(
                        Bias = PrimitiveLayouts.I32.readBytes(buf, offset),
                        StandardName = PrimitiveArrayLayouts.uShortArray(32).readBytes(buf, offset + 4),
                        StandardDate = SYSTEMTIME.TYPE_LAYOUT.readBytes(buf, offset + 68),
                        StandardBias = PrimitiveLayouts.I32.readBytes(buf, offset + 84),
                        DaylightName = PrimitiveArrayLayouts.uShortArray(32).readBytes(buf, offset + 88),
                        DaylightDate = SYSTEMTIME.TYPE_LAYOUT.readBytes(buf, offset + 152),
                        DaylightBias = PrimitiveLayouts.I32.readBytes(buf, offset + 168),
                    )
                },
                writeBytesFn = { buf, offset, value ->
                    PrimitiveLayouts.I32.writeBytes(buf, offset, value.Bias)
                    PrimitiveArrayLayouts.uShortArray(32).writeBytes(buf, offset + 4, value.StandardName)
                    SYSTEMTIME.TYPE_LAYOUT.writeBytes(buf, offset + 68, value.StandardDate)
                    PrimitiveLayouts.I32.writeBytes(buf, offset + 84, value.StandardBias)
                    PrimitiveArrayLayouts.uShortArray(32).writeBytes(buf, offset + 88, value.DaylightName)
                    SYSTEMTIME.TYPE_LAYOUT.writeBytes(buf, offset + 152, value.DaylightDate)
                    PrimitiveLayouts.I32.writeBytes(buf, offset + 168, value.DaylightBias)
                },
            )

        public val DEFAULT: TIME_ZONE_INFORMATION
            get() = zeroedStruct(TYPE_LAYOUT)
    }
}

public typealias PTIME_ZONE_INFORMATION = ULong
public typealias LPTIME_ZONE_INFORMATION = ULong

public class DYNAMIC_TIME_ZONE_INFORMATION(
    public var Bias: LONG = 0,
    public var StandardName: UShortArray = UShortArray(32),
    public var StandardDate: SYSTEMTIME = SYSTEMTIME(),
    public var StandardBias: LONG = 0,
    public var DaylightName: UShortArray = UShortArray(32),
    public var DaylightDate: SYSTEMTIME = SYSTEMTIME(),
    public var DaylightBias: LONG = 0,
    public var TimeZoneKeyName: UShortArray = UShortArray(128),
    public var DynamicDaylightTimeDisabled: BOOLEAN = 0u,
)

public typealias PDYNAMIC_TIME_ZONE_INFORMATION = ULong

public expect fun GetTimeZoneInformation(lpTimeZoneInformation: LPTIME_ZONE_INFORMATION): DWORD
