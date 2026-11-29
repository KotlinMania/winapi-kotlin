// port-lint: source shared/in6addr.rs
package io.github.kotlinmania.winapi.shared.in6addr

import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.winapi.internal.structTypeLayout
import io.github.kotlinmania.winapi.internal.zeroedStruct

public class In6AddrU(
    public var Byte: UByteArray = UByteArray(16),
) {
    init {
        require(Byte.size == 16) { "IN6_ADDR must be 16 bytes, got ${Byte.size}" }
    }

    public var Word: UShortArray
        get() {
            val result = UShortArray(8)
            for (i in 0 until 8) {
                val b1 = Byte[i * 2].toUInt()
                val b2 = Byte[i * 2 + 1].toUInt()
                result[i] = (b1 or (b2 shl 8)).toUShort()
            }
            return result
        }
        set(value) {
            for (i in 0 until minOf(8, value.size)) {
                Byte[i * 2] = (value[i].toUInt() and 0xFFu).toUByte()
                Byte[i * 2 + 1] = ((value[i].toUInt() shr 8) and 0xFFu).toUByte()
            }
        }
}

public data class IN6_ADDR(
    public var u: In6AddrU = In6AddrU(),
) {
    public constructor(bytes: UByteArray) : this(In6AddrU(bytes))

    public val bytes: UByteArray
        get() = u.Byte

    public val words: UShortArray
        get() = u.Word

    public companion object {
        public val TYPE_LAYOUT: TypeLayout<IN6_ADDR> =
            structTypeLayout(
                sizeBytes = 16L,
                alignBytes = 2L,
                readNativeFn = { addr -> IN6_ADDR(PrimitiveArrayLayouts.uByteArray(16).readNative(addr)) },
                writeNativeFn = { addr, value -> PrimitiveArrayLayouts.uByteArray(16).writeNative(addr, value.bytes) },
                readBytesFn = { buf, offset -> IN6_ADDR(PrimitiveArrayLayouts.uByteArray(16).readBytes(buf, offset)) },
                writeBytesFn = { buf, offset, value ->
                    PrimitiveArrayLayouts.uByteArray(16).writeBytes(buf, offset, value.bytes)
                },
            )

        public val DEFAULT: IN6_ADDR
            get() = zeroedStruct(TYPE_LAYOUT)
    }
}

public typealias In6Addr = IN6_ADDR
public typealias PIN6_ADDR = ULong
public typealias LPIN6_ADDR = ULong
