// port-lint: source shared/guiddef.rs
package io.github.kotlinmania.winapi.shared.guiddef

import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.winapi.CUlong
import io.github.kotlinmania.winapi.CUshort

// GUID definition.
//
// Rust upstream uses the `STRUCT!` macro to derive Debug + Copy + Clone
// on a layout-compatible struct. Kotlin's data class gives equivalent
// equality / debug / clone semantics; the 8-byte Data4 array is modeled
// as a fixed-length UByteArray and equality is implemented manually
// because UByteArray uses reference equality by default.

class GUID(
    val Data1: CUlong,
    val Data2: CUshort,
    val Data3: CUshort,
    val Data4: UByteArray,
) {
    init {
        require(Data4.size == 8) { "GUID.Data4 must be 8 bytes" }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is GUID) return false
        return Data1 == other.Data1 &&
            Data2 == other.Data2 &&
            Data3 == other.Data3 &&
            Data4.contentEquals(other.Data4)
    }

    override fun hashCode(): Int {
        var h = Data1.hashCode()
        h = 31 * h + Data2.hashCode()
        h = 31 * h + Data3.hashCode()
        h = 31 * h + Data4.contentHashCode()
        return h
    }

    override fun toString(): String =
        "GUID(Data1=$Data1, Data2=$Data2, Data3=$Data3, Data4=[${Data4.joinToString()}])"

    companion object {
        fun typeLayout(): TypeLayout<GUID> =
            object : TypeLayout<GUID> {
                override val alignBytes: Long = 4L
                override val sizeBytes: Long = 16L

                override fun readNative(addr: Long): GUID =
                    GUID(
                        Data1 = PrimitiveLayouts.U32.readNative(addr),
                        Data2 = PrimitiveLayouts.U16.readNative(addr + 4L),
                        Data3 = PrimitiveLayouts.U16.readNative(addr + 6L),
                        Data4 = PrimitiveArrayLayouts.uByteArray(8).readNative(addr + 8L),
                    )

                override fun writeNative(addr: Long, value: GUID) {
                    PrimitiveLayouts.U32.writeNative(addr, value.Data1)
                    PrimitiveLayouts.U16.writeNative(addr + 4L, value.Data2)
                    PrimitiveLayouts.U16.writeNative(addr + 6L, value.Data3)
                    PrimitiveArrayLayouts.uByteArray(8).writeNative(addr + 8L, value.Data4)
                }

                override fun readBytes(buf: ByteArray, offset: Int): GUID =
                    GUID(
                        Data1 = PrimitiveLayouts.U32.readBytes(buf, offset),
                        Data2 = PrimitiveLayouts.U16.readBytes(buf, offset + 4),
                        Data3 = PrimitiveLayouts.U16.readBytes(buf, offset + 6),
                        Data4 = PrimitiveArrayLayouts.uByteArray(8).readBytes(buf, offset + 8),
                    )

                override fun writeBytes(buf: ByteArray, offset: Int, value: GUID) {
                    PrimitiveLayouts.U32.writeBytes(buf, offset, value.Data1)
                    PrimitiveLayouts.U16.writeBytes(buf, offset + 4, value.Data2)
                    PrimitiveLayouts.U16.writeBytes(buf, offset + 6, value.Data3)
                    PrimitiveArrayLayouts.uByteArray(8).writeBytes(buf, offset + 8, value.Data4)
                }
            }

        fun default(): GUID {
            val layout = typeLayout()
            val ptr = kmAllocZeroed(layout.sizeBytes, layout.alignBytes)
            val res = layout.readNative(ptr)
            kmDealloc(ptr, layout.sizeBytes, layout.alignBytes)
            return res
        }
    }
}

typealias LPGUID = ULong
typealias LPCGUID = ULong
typealias IID = GUID
typealias LPIID = ULong

typealias CLSID = GUID
typealias LPCLSID = ULong

typealias FMTID = GUID
typealias LPFMTID = ULong

typealias REFGUID = ULong
typealias REFIID = ULong
typealias REFCLSID = ULong
typealias REFFMTID = ULong

/** Expansion of upstream `DEFINE_GUID!{IID_NULL, 0x00..., 0x0000, ... }`. */
val IID_NULL: GUID =
    GUID(
        Data1 = 0u,
        Data2 = 0u,
        Data3 = 0u,
        Data4 = ubyteArrayOf(0u, 0u, 0u, 0u, 0u, 0u, 0u, 0u),
    )

fun IsEqualGUID(g1: GUID, g2: GUID): Boolean = g1 == g2
