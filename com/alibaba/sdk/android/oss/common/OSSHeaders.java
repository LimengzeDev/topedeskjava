package com.alibaba.sdk.android.oss.common;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;

public interface OSSHeaders extends HttpHeaders {
   String ACCESS_CONTROL_ALLOW_HEADERS = "Access-Control-Allow-Headers";
   String ACCESS_CONTROL_ALLOW_METHODS = "Access-Control-Allow-Methods";
   String ACCESS_CONTROL_ALLOW_ORIGIN = "Access-Control-Allow-Origin";
   String ACCESS_CONTROL_EXPOSE_HEADERS = "Access-Control-Expose-Headers";
   String ACCESS_CONTROL_MAX_AGE = "Access-Control-Max-Age";
   String ACCESS_CONTROL_REQUEST_HEADER = "Access-Control-Request-Headers";
   String ACCESS_CONTROL_REQUEST_METHOD = "Access-Control-Request-Method";
   String COPY_OBJECT_METADATA_DIRECTIVE = "x-oss-metadata-directive";
   String COPY_OBJECT_SOURCE = "x-oss-copy-source";
   String COPY_OBJECT_SOURCE_IF_MATCH = "x-oss-copy-source-if-match";
   String COPY_OBJECT_SOURCE_IF_MODIFIED_SINCE = "x-oss-copy-source-if-modified-since";
   String COPY_OBJECT_SOURCE_IF_NONE_MATCH = "x-oss-copy-source-if-none-match";
   String COPY_OBJECT_SOURCE_IF_UNMODIFIED_SINCE = "x-oss-copy-source-if-unmodified-since";
   String COPY_SOURCE_RANGE = "x-oss-copy-source-range";
   String GET_OBJECT_IF_MATCH = "If-Match";
   String GET_OBJECT_IF_MODIFIED_SINCE = "If-Modified-Since";
   String GET_OBJECT_IF_NONE_MATCH = "If-None-Match";
   String GET_OBJECT_IF_UNMODIFIED_SINCE = "If-Unmodified-Since";
   String HEAD_OBJECT_IF_MATCH = "If-Match";
   String HEAD_OBJECT_IF_MODIFIED_SINCE = "If-Modified-Since";
   String HEAD_OBJECT_IF_NONE_MATCH = "If-None-Match";
   String HEAD_OBJECT_IF_UNMODIFIED_SINCE = "If-Unmodified-Since";
   String ORIGIN = "origin";
   String OSS_CANNED_ACL = "x-oss-acl";
   String OSS_HASH_CRC64_ECMA = "x-oss-hash-crc64ecma";
   String OSS_HASH_SHA1 = "x-oss-hash-sha1";
   String OSS_HEADER_REQUEST_ID = "x-oss-request-id";
   String OSS_HEADER_SYMLINK_TARGET = "x-oss-symlink-target";
   String OSS_NEXT_APPEND_POSITION = "x-oss-next-append-position";
   String OSS_OBJECT_TYPE = "x-oss-object-type";
   String OSS_PREFIX = "x-oss-";
   String OSS_SECURITY_TOKEN = "x-oss-security-token";
   String OSS_SERVER_SIDE_ENCRYPTION = "x-oss-server-side-encryption";
   String OSS_USER_METADATA_PREFIX = "x-oss-meta-";
   String OSS_VERSION_ID = "x-oss-version-id";
   String STORAGE_CLASS = "x-oss-storage-class";
}
