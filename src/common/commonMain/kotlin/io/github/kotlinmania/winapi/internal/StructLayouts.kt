package io.github.kotlinmania.winapi.internal

import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.mem.TypeLayout

internal fun <T> structTypeLayout(
    sizeBytes: Long,
    alignBytes: Long,
    readNativeFn: (Long) -> T,
    writeNativeFn: (Long, T) -> Unit,
    readBytesFn: (ByteArray, Int) -> T,
    writeBytesFn: (ByteArray, Int, T) -> Unit,
): TypeLayout<T> =
    object : TypeLayout<T> {
        override val alignBytes: Long = alignBytes
        override val sizeBytes: Long = sizeBytes

        override fun readNative(addr: Long): T = readNativeFn(addr)

        override fun writeNative(addr: Long, value: T) {
            writeNativeFn(addr, value)
        }

        override fun readBytes(buf: ByteArray, offset: Int): T = readBytesFn(buf, offset)

        override fun writeBytes(buf: ByteArray, offset: Int, value: T) {
            writeBytesFn(buf, offset, value)
        }
    }

internal fun <T> zeroedStruct(layout: TypeLayout<T>): T {
    val ptr = kmAllocZeroed(layout.sizeBytes, layout.alignBytes)
    val res = layout.readNative(ptr)
    kmDealloc(ptr, layout.sizeBytes, layout.alignBytes)
    return res
}
