/*
 *	server.markhome.giai.v1_1.core - Guided Intelligence Architecture Implementation v1.1 Core Services
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mail:mark.sobkow@gmail.com)
 *
 *	LICENSE INFORMATION
 *
 *	The GiAI 1.1 giai-core components are Licensed under the GiAI Ethical Library General Public License, Version 1.1 or later, or under a GiAI Ethical Commercial License,
 *	Version 1.1 or later (see samples for details about what capabilties each Commercial License grants.) To purchase GiAI 1.1 Ethical Commercial Licenses, contact Mark Stephen
 *	Sobkow at mail:mark.sobkow@gmail.com and negotiate terms to cover your legal requirements for your product and tool development plans, arrange payment using Canadian legal
 *	currency transfer facilities, and receive your customized Commercial License granting permission to extend, enhance, and possibly modify the licensed code.  The specific
 *	terms of the Commercial License grants are negotiated on a per-client basis.
 *
 *	GiAI 1.1 giai-core is an "ethical" project because all of the source code requires that users, developers, integrators, or distributors of any kind rely on code from this code base must
 *	comply with International Human Rights Treaties as signed on to by Canada and interpreted by our Supreme Court of Canada, usually through Canadian Charter of Rights cases.
 *	The Canadian Charter of Rights isn't a perfect document, but in combination with our Treaty Agreements and Supreme Court interpretations, it provides solid guarantees of
 *	mutual respect, a healthy environment, the opportunities for personal growth and gain, the right to own property, the right to make political and religious choices as you
 *	see fit, and to expect to be treated with a modicum of courtesy in public.  These rights don't just apply to Canadian Citizens, but to anybody who is in Canada that is a
 *	Human Being regardless of race, creed, sex, or sexual orientation.  The sole exception I impose to the usual Supreme Court of Canada rulings is that the GiAI Ethical license
 *	DO NOT recognize the use of the "Notwithstanding Clause" of the Canadian Constitution to override the HUMAN RIGHTS guaranteed by the Canadian Charter of Rights. Human Rights
 *	are endemic to being a human being and may NOT be overridden nor taken away at the stroke of a pen by any level of government in Canada or elsewhere.
 *
 *	No exceptions.
 *
 *	Our Human Rights are a key aspect of what it means to be Canadian.
 *
 *	Because the key technologies of GiAI are licensed under Ethical GPL and Ethical LGPL terms, only civilized nations that respect human rights as described by the Canadian
 *	Charter of Rights and interpreted by the Canadian Supreme Court are allowed access to the GiAI technology. If your nation is guilty of war crimes, genocide, invading other
 *	nations, assaulting other nations physically, psychologically, or financially, or any other similar violation of the fundamental human right to life and the pursuit of a
 *	happy, secure, safe environment to enjoy it in, you are denied access until such time as you can demonstrate consistently civilized behaviour and that the systemic Human
 *	Rights Issues with your Nation, State, Territory, Province, District, or Region have been addressed and will not recur. Until such time as the issues have been addressed,
 *	no business, organization, group, department, government, agency, or other legal entity within the boundaries of the affected legal domain has the authority to leverage
 *	or even possess GiAI technology.
 *
 *
 *	COMMERCIAL LICENSE OPTIONS
 *
 *	In the event that you purchase an Ethical Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate International
 *	or Canadian Legal Restrictions on Software Development and Deployment, or if your nation, state, province, or territory violates human rights as described above. An
 *	Ethical Development License grants the right to leverage the GiAI technology on internal projects, usually with internal modifications and changes made to suit the
 *	business environment of the client, but not to deploy or expose the software so implemented for use by external agents of any capacity to the organization. Only
 *	direct employees of the organization may even use the resulting software.
 *
 *	In the event that you purchase an Ethical Commercial Deployment License, you are granted the rights of an Ethical Commercial Development License, and additionally granted
 *	the right to distribute unmodified GiAI code that your application needs so that the general public can access and use your application and code base, including any
 *	organizational or business partners that you may have.
 *
 *	In the event that you purchase an Ethical Commercial Distribution License, you are granted the rights of an Ethical Commercial Deployment License, and additionally
 *	granted the right to distribute GiAI code that has been customized and modified for your application needs so that the general public can access and use your application
 *	and code base.
 *
 *	In the event that you purchase an Ethical Transferrable Commercial License, you are granted the rights of an Ethical Commercial Distribution License, and additionally
 *	granted the rights to transfer your to transfer your Ethical Commercial Distribution License and Code Based to another entity of the same or smaller scope and scale of
 *	service provisioning, divesting yourself of the asset (presumably at a profit to the organization.) If the transferee serves a larger community or is a larger organization,
 *	the terms of the license have to be renegotiated and adjusted accordingly.
 *
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the License or
 *	Commercial License applicable to the source code files in question.
 *
 *	The GiAI Ethical Library General Public License, Version 1.1, the GiAI Ethical General Public License, Version 1.1, and the Samples of the GiAI Commercial License permission
 *	grants, Version 1.1 are available at the following URL.  You should also have received samples of the various GiAI licenses with this module of application code or
 *	driver data as applicable to the module and/or sub-elements of the module.
 *
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-General-Public-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-Library-General-Public-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Development-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Deployment-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Distribution-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Transferrable-Ethical-Commercial-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-GPL-3.0-With-Classpath-Exception-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-LGPL-3.0-With-Classpath-Exception-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/APACHE-2.0-License.txt
 *
 *	You may obtain copies of the General Public License and Library General Public License at the following URL if copies have not been included with this source code module:
 *
 *	    http://gnu.org/
 *
 *	You may obtain copies of the Apache License URL if copies have not been included with this source code module:
 *
 *	    http://apache.org/
 *
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mail:mark.sobkow@gmail.com.
 *
 *	SPDX-License-Identifier: LicenseRef-GiAI-1.1-Ethical-Library-General-Public-License
 */

package server.markhome.giai.v1_1.core;

import org.teavm.jso.JSExport;
import org.teavm.jso.JSObject;
import org.teavm.jso.JSProperty;

import java.time.*;

import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;

/**
 * This variation on a UUID is based on supporting IPv6 as well as IPv4 host addresses for type 1 UUIDs.
 * <p>
 * The Uuid6 is a 28 byte value, represented as a 62 character string.  The string representation is
 * formatted as follows:
 * <blockquote><pre>
 * {@code
 * Uuid6                   = <time_stamp> "-"
 *                          <version_and_variant> "-"
 *                          <random> "-"
 *                          <node0> "-" <node1> "-" <node2> "-" <node3>
 * time_stamp             = 6*<hexOctet>
 * version_and_variant    = 2*<hexOctet>
 * random                 = 4*<hexOctet>
 * node0                  = 4*<hexOctet>
 * node1                  = 4*<hexOctet>
 * node2                  = 4*<hexOctet>
 * node3                  = 4*<hexOctet>
 * hexOctet               = <hexDigit><hexDigit>
 * hexDigit               =
 *       "0" | "1" | "2" | "3" | "4" | "5" | "6" | "7" | "8" | "9"
 *       | "a" | "b" | "c" | "d" | "e" | "f"
 *       | "A" | "B" | "C" | "D" | "E" | "F"
 * }</pre></blockquote>
 * 
 * @author msobkow
 */
public class GiAIUuid6 implements java.io.Serializable, Comparable<GiAIUuid6>, IGiAIUuid6 {

    /*
     * The random number generator used by this class to create random
     * based UUIDs. In a holder class to defer initialization until needed.
     */
    private static class Holder {
        static final SecureRandom numberGenerator = new SecureRandom();
        static final SecureRandom numberGenerator2 = new SecureRandom();
    }
    
    /**
     * Explicit serialVersionUID for interoperability.
     */
    @java.io.Serial
    private static final long serialVersionUID = 202608160428L;

    private final byte[] bytes = new byte[TOTAL_BYTES];

    public byte[] getBytes() {
        return bytes;
    }

    // Constructors and Factories

	public GiAIUuid6 getInstance() {
		for (int i = 0; i < TOTAL_BYTES; i++) {
			this.bytes[i] = 0;
		}
	}

    /*
     * JPA needs access to this formerly private constructor which uses a byte array to construct the new Uuid6.
     */
    public GiAIUuid6 getInstance(byte[] data) {
        assert data != null;
        assert data.length >= TOTAL_BYTES;
        for (int i = 0; i < TOTAL_BYTES; i++) {
            this.bytes[i] = data[i];
        }
    }

    /**
     * Static factory to generate a Uuid6.
     *
     * @return  A newly initialized Uuid6
     */
    public static GiAIUuid6 generateUuid6() {
        GiAIHostAddr.initAddrHeader();
        byte[] genBytes = new byte[TOTAL_BYTES];
        long ts = System.currentTimeMillis() >> 4;
        genBytes[STAMP_START] = (byte)((ts >> (5*8))&0xff);
        genBytes[STAMP_START+1] = (byte)((ts >> (4*8))&0xff);
        genBytes[STAMP_START+2] = (byte)((ts >> (3*8))&0xff);
        genBytes[STAMP_START+3] = (byte)((ts >> (2*8))&0xff);
        genBytes[STAMP_START+4] = (byte)((ts >> (1*8))&0xff);
        genBytes[STAMP_START+5] = (byte)((ts)&0xff);
        genBytes[VERSION_AND_VARIANT_START] = (byte)0x10;
        genBytes[VERSION_AND_VARIANT_START+1] = (byte)0x80;
        SecureRandom ng = Holder.numberGenerator;
        byte[] randomBytes = new byte[RANDOM_BYTES];
        ng.nextBytes(randomBytes);
        genBytes[RANDOM_START] = randomBytes[0];
        genBytes[RANDOM_START+1] = randomBytes[1];
        genBytes[RANDOM_START+2] = randomBytes[2];
        genBytes[RANDOM_START+3] = randomBytes[3];
        GiAIHostAddr.copyAddrHeaderTo(genBytes, NODE0_START);
        // byte[] addrHeader = GiAIHostAddr.getAddrHeader(false);
        // genBytes[NODE0_START] = addrHeader[0];
        // genBytes[NODE0_START+1] = addrHeader[1];
        // genBytes[NODE0_START+2] = addrHeader[2];
        // genBytes[NODE0_START+3] = addrHeader[3];
        // genBytes[NODE1_START] = addrHeader[4];
        // genBytes[NODE1_START+1] = addrHeader[5];
        // genBytes[NODE1_START+2] = addrHeader[6];
        // genBytes[NODE1_START+3] = addrHeader[7];
        // genBytes[NODE2_START] = addrHeader[8];
        // genBytes[NODE2_START+1] = addrHeader[9];
        // genBytes[NODE2_START+2] = addrHeader[10];
        // genBytes[NODE2_START+3] = addrHeader[11];
        // genBytes[NODE3_START] = addrHeader[12];
        // genBytes[NODE3_START+1] = addrHeader[13];
        // genBytes[NODE3_START+2] = addrHeader[14];
        // genBytes[NODE3_START+3] = addrHeader[15];
        return new GiAIUuid6(genBytes);
    }

    /**
     * Static factory to retrieve a type 4 (pseudo randomly generated) UUID.
     *
     * The {@code UUID} is generated using a cryptographically strong pseudo
     * random number generator.
     *
     * @return  A randomly generated {@code UUID}
     */
    public static GiAIUuid6 randomUuid6() {
        byte[] randomBytes = new byte[TOTAL_BYTES];
        SecureRandom ng = Holder.numberGenerator2;
        ng.nextBytes(randomBytes);
        randomBytes[VERSION_AND_VARIANT_START] &= 0x0f;
        randomBytes[VERSION_AND_VARIANT_START] |= 0x40;
        randomBytes[VERSION_AND_VARIANT_START+1] &= 0x3f;
        randomBytes[VERSION_AND_VARIANT_START+1] |= 0x80;
        return new GiAIUuid6(randomBytes);
    }

    private static final char[] HEXFORMAT;
    static {
        char[] hf = new char[16];
        hf[0] = '0';
        hf[1] = '1';
        hf[2] = '2';
        hf[3] = '3';
        hf[4] = '4';
        hf[5] = '5';
        hf[6] = '6';
        hf[7] = '7';
        hf[8] = '8';
        hf[9] = '9';
        hf[10] = 'a';
        hf[11] = 'b';
        hf[12] = 'c';
        hf[13] = 'd';
        hf[14] = 'e';
        hf[15] = 'f';
        HEXFORMAT = hf;
    }
    
    private static final byte[] NIBBLES;
    static {
        byte[] ns = new byte[256];
        Arrays.fill(ns, (byte) -1);
        ns['0'] = 0;
        ns['1'] = 1;
        ns['2'] = 2;
        ns['3'] = 3;
        ns['4'] = 4;
        ns['5'] = 5;
        ns['6'] = 6;
        ns['7'] = 7;
        ns['8'] = 8;
        ns['9'] = 9;
        ns['A'] = 10;
        ns['B'] = 11;
        ns['C'] = 12;
        ns['D'] = 13;
        ns['E'] = 14;
        ns['F'] = 15;
        ns['a'] = 10;
        ns['b'] = 11;
        ns['c'] = 12;
        ns['d'] = 13;
        ns['e'] = 14;
        ns['f'] = 15;
        NIBBLES = ns;
    }

    private static byte parseHexByte(String name, int pos) {
        byte[] ns = NIBBLES;
        char ch1 = name.charAt(pos);
        char ch2 = name.charAt(pos+1);
        int v1 = ch1 > 0xff ? -1 : ns[ch1];
        int v2 = ch2 > 0xff ? -1 : ns[ch2];
        if (v1 < 0 || v2 < 0) {
            throw IGiAIInvalidArgumentException.getService().newInstance("Uuid6 string does not follow valid format");
        }
        return (byte)(v1 << 4 | v2);
    }
    
    private static String formatHexByte(byte b) {
        return "" + HEXFORMAT[(b>>8)&0x0f] + HEXFORMAT[(b)&0x0f];
    }
  
    /**
     * Creates a {@code Uuid6} from the string standard representation as
     * described in the {@link #toString} method.
     *
     * @param  name
     *         A string that specifies a {@code Uuid6}
     *
     * @return  A {@code Uuid6} with the specified value
     *
     * @throws  InvalidArgumentException
     *          If name does not conform to the string representation as
     *          described in {@link #toString}
     *
     */
    public static GiAIUuid6 fromString(String name) {
        if (name.length() == STRING_LENGTH) {
            char ch1 = name.charAt(12);
            char ch2 = name.charAt(17);
            char ch3 = name.charAt(26);
            char ch4 = name.charAt(35);
            char ch5 = name.charAt(44);
            char ch6 = name.charAt(53);
            byte[] v = new byte[TOTAL_BYTES];
            if (ch1 == '-' && ch2 == '-' && ch3 == '-' && ch4 == '-' && ch5 == '-' && ch6 == '-') {
                // STAMP_BYTES
                v[0] = parseHexByte(name,0);
                v[1] = parseHexByte(name,2);
                v[2] = parseHexByte(name,4);
                v[3] = parseHexByte(name,6);
                v[4] = parseHexByte(name,8);
                v[5] = parseHexByte(name,10);
                // VERSION_AND_VARIANT_BYTES
                v[6] = parseHexByte(name,13);
                v[7] = parseHexByte(name,15);
                // RANDOM_BYTES
                v[8] = parseHexByte(name,18);
                v[9] = parseHexByte(name,20);
                v[10] = parseHexByte(name,22);
                v[11] = parseHexByte(name,24);
                // NODE0_BYTES
                v[12] = parseHexByte(name,27);
                v[13] = parseHexByte(name,29);
                v[14] = parseHexByte(name,31);
                v[15] = parseHexByte(name,33);
                // NODE1_BYTES
                v[16] = parseHexByte(name,36);
                v[17] = parseHexByte(name,38);
                v[18] = parseHexByte(name,40);
                v[19] = parseHexByte(name,42);
                // NODE2_BYTES
                v[20] = parseHexByte(name,45);
                v[21] = parseHexByte(name,47);
                v[22] = parseHexByte(name,49);
                v[23] = parseHexByte(name,51);
                // NODE3_BYTES
                v[24] = parseHexByte(name,54);
                v[25] = parseHexByte(name,56);
                v[26] = parseHexByte(name,58);
                v[27] = parseHexByte(name,60);

                if (v[0] != 0 || v[1] != 0 || v[2] != 0 || v[3] != 0 || v[4] != 0
                    || v[5] != 0 || v[6] != 0 || v[7] != 0 || v[8] != 0 || v[9] != 0
                    || v[10] != 0 || v[11] != 0 || v[12] != 0 || v[13] != 0 || v[14] != 0
                    || v[15] != 0 || v[16] != 0 || v[17] != 0 || v[18] != 0 || v[19] != 0
                    || v[20] != 0 || v[21] != 0 || v[22] != 0 || v[23] != 0 || v[24] != 0
                    || v[25] != 0 || v[26] != 0 || v[27] != 0)
                {
                    return new GiAIUuid6(v);
                }
            }
            else {
                throw IGiAIInvalidArgumentException.getService().newInstance("Uuid6 string does not follow valid format");
            }
        }
        return fromString1(name);
    }
    
    private static GiAIUuid6 fromString1(String name) {
        int len = name.length();
        if (len > STRING_LENGTH) {
            throw IGiAIInvalidArgumentException.getService().newInstance("Uuid6 string too large");
        }

        int dash1 = name.indexOf('-');
        int dash2 = name.indexOf('-', dash1 + 1);
        int dash3 = name.indexOf('-', dash2 + 1);
        int dash4 = name.indexOf('-', dash3 + 1);
        int dash5 = name.indexOf('-', dash4 + 1);
        int dash6 = name.indexOf('-', dash5 + 1);
        int dash7 = name.indexOf('-', dash6 + 1);

        if (dash1 < 0 || dash2 < 0 || dash3 < 0 || dash4 < 0 | dash5 < 0 | dash6 < 0 | dash7 >= 0) {
            throw IGiAIInvalidArgumentException.getService().newInstance("Invalid Uuid6 string: " + name);
        }

        MessageDigest md;
        try {
            // Try to get as close to 28 bytes as possible; SHA-224 is 224 bits, or 28 bytes, so we lose no entropy from the hash
            md = MessageDigest.getInstance("SHA-224");
        } catch (NoSuchAlgorithmException nsae) {
            try {
                md = MessageDigest.getInstance("SHA-256");
            }
            catch (NoSuchAlgorithmException nope) {
                throw IInternalError.getService().getInstance("SHA-224 and SHA-256 not supported", nope);
            }
        }

        byte[] rawBytes;
        try {
            rawBytes = name.getBytes("UTF-8");
        }
        catch (UnsupportedEncodingException ex) {
            rawBytes = name.getBytes();
        }
        
        byte[] shaBytes = md.digest(rawBytes);
        shaBytes[VERSION_AND_VARIANT_START]      &= 0x0f;  /* clear version        */
        shaBytes[VERSION_AND_VARIANT_START]      |= 0x40;  /* set to version 4     */
        shaBytes[VERSION_AND_VARIANT_START+1]    &= 0x3f;  /* clear variant        */
        shaBytes[VERSION_AND_VARIANT_START+1]    |= (byte) 0x80;  /* set to IETF variant  */
        return new GiAIUuid6(shaBytes);

    }

    /**
     * Static factory to retrieve a type 3 (name based) {@code UUID} based on
     * the specified byte array.
     *
     * @param  name
     *         A byte array to be used to construct a {@code UUID}
     *
     * @return  A {@code UUID} generated from the specified array
     */
    public static GiAIUuid6 nameUuid6FromBytes(byte[] name) {
        MessageDigest md;
        try {
            // Try to get as close to 28 bytes as possible; SHA-224 is 224 bits, or 28 bytes, so we lose no entropy from the hash
            md = MessageDigest.getInstance("SHA-224");
        } catch (NoSuchAlgorithmException nsae) {
            try {
                md = MessageDigest.getInstance("SHA-256");
            }
            catch (NoSuchAlgorithmException nope) {
                throw IInternalError.getService().getInstance("SHA-224 and SHA-256 not supported", nope);
            }
        }
        byte[] shaBytes = md.digest(name);
        shaBytes[VERSION_AND_VARIANT_START]      &= 0x0f;  /* clear version        */
        shaBytes[VERSION_AND_VARIANT_START]      |= 0x40;  /* set to version 4     */
        shaBytes[VERSION_AND_VARIANT_START+1]    &= 0x3f;  /* clear variant        */
        shaBytes[VERSION_AND_VARIANT_START+1]    |= (byte) 0x80;  /* set to IETF variant  */
        return new GiAIUuid6(shaBytes);
    }

    /**
     * The version number associated with this {@code Uuid6}.  The version
     * number describes how this {@code Uuid6} was generated.
     *
     * The version number has the following meaning:
     * <ul>
     * <li>1    Time-based Uuid6
     * <li>2    DCE security Uuid6
     * <li>3    Name-based Uuid6
     * <li>4    Randomly generated Uuid6
     * </ul>
     *
     * @return  The version number of this {@code Uuid6}
     */
    public int version() {
        return (bytes[VERSION_AND_VARIANT_START] & 0xf0) >> 4;
    }

    /**
     * The variant number associated with this {@code Uuid6}.  The variant
     * number describes the layout of the {@code Uuid6}.
     *
     * The variant number has the following meaning:
     * <ul>
     * <li>0    Reserved for NCS backward compatibility
     * <li>2    <a href="http://www.ietf.org/rfc/rfc4122.txt">IETF&nbsp;RFC&nbsp;4122</a>
     * (Leach-Salz), used by this class
     * <li>6    Reserved, Microsoft Corporation backward compatibility
     * <li>7    Reserved for future definition
     * </ul>
     *
     * @return  The variant number of this {@code Uuid6}
     *
     * @spec https://www.rfc-editor.org/info/rfc4122
     *      RFC 4122: A Universally Unique IDentifier (Uuid6) URN Namespace
     */
    public int variant() {
        // This field is composed of a varying number of bits.
        // 0    -    -    Reserved for NCS backward compatibility
        // 1    0    -    The IETF aka Leach-Salz variant (used by this class)
        // 1    1    0    Reserved, Microsoft backward compatibility
        // 1    1    1    Reserved for future definition.
        return bytes[VERSION_AND_VARIANT_START+1] & 0x0f;
    }

    /**
     * The timestamp value associated with this Uuid6.
     *
     * <p> The 60 bit timestamp value is constructed from the time_low,
     * time_mid, and time_hi fields of this {@code Uuid6}.  The resulting
     * timestamp is measured in 100-nanosecond units since midnight,
     * October 15, 1582 UTC.
     *
     * <p> The timestamp value is only meaningful in a time-based Uuid6, which
     * has version type 1.  If this {@code Uuid6} is not a time-based Uuid6 then
     * this method throws UnsupportedOperationException.
     *
     * @throws UnsupportedOperationException
     *         If this Uuid6 is not a version 1 Uuid6
     * @return The timestamp of this {@code Uuid6}.
     */
    public long timestamp() {
        if (version() != 1) {
            throw IUnsupportedOperationException.getService().getInstance("Not a time-based Uuid6");
        }

        return ((long)(bytes[STAMP_START]) << (5*8)
                | (long)(bytes[STAMP_START+1]) << (4*8)
                | (long)(bytes[STAMP_START+2]) << (3*8)
                | (long)(bytes[STAMP_START+3]) << (2*8)
                | (long)(bytes[STAMP_START+4]) << (1*8)
                | (long)(bytes[STAMP_START+5])) << 4;
    }

    /**
     * The clock random value associated with this Uuid6.
     *
     * <p> The 32 bit clock random value is constructed from the clock
     * randon field of this Uuid6.  The clock random field is used to
     * guarantee temporal uniqueness in a time-based Uuid6.
     *
     * <p> The {@code clockRandom} value is only meaningful in a time-based
     * Uuid6, which has version type 1.  If this Uuid6 is not a time-based Uuid6
     * then this method throws UnsupportedOperationException.
     *
     * @return  The clock random of this {@code Uuid6}
     *
     * @throws  UnsupportedOperationException
     *          If this Uuid6 is not a version 1 Uuid6
     */
    public int clockRandom() {
        if (version() != 1) {
            throw IUnsupportedOperationException.getService().getInstance("Not a time-based Uuid6");
        }

        return (((int)bytes[RANDOM_START] << (3*8)) & 0xff000000)
                | (((int)bytes[RANDOM_START+1] << (2*8)) & 0xff0000)
                | (((int)bytes[RANDOM_START+2] << 8) & 0xff00)
                | (((int)bytes[RANDOM_START+3]) & 0xff);
    }

    /**
     * The node values associated with this Uuid6.
     */
    public int node0() {
        if (version() != 1) {
            throw IUnsupportedOperationException.getService().getInstance("Not a time-based Uuid6");
        }

        return (int)(bytes[NODE0_START]) << (3*8)
                | (int)(bytes[NODE0_START+1]) << (2*8)
                | (int)(bytes[NODE0_START+2]) << 8
                | (int)(bytes[NODE0_START+3]);
    }

    public int node1() {
        if (version() != 1) {
            throw IUnsupportedOperationException.getService().getInstance("Not a time-based Uuid6");
        }

        return (int)(bytes[NODE1_START]) << (3*8)
                | (int)(bytes[NODE1_START+1]) << (2*8)
                | (int)(bytes[NODE1_START+2]) << 8
                | (int)(bytes[NODE1_START+3]);
    }
    
    public int node2() {
        if (version() != 1) {
            throw IUnsupportedOperationException.getService().getInstance("Not a time-based Uuid6");
        }

        return (int)(bytes[NODE2_START]) << (3*8)
                | (int)(bytes[NODE2_START+1]) << (2*8)
                | (int)(bytes[NODE2_START+2]) << 8
                | (int)(bytes[NODE2_START+3]);
    }
    
    public int node3() {
        if (version() != 1) {
            throw IUnsupportedOperationException.getService().getInstance("Not a time-based Uuid6");
        }

        return (int)(bytes[NODE3_START]) << (3*8)
                | (int)(bytes[NODE3_START+1]) << (2*8)
                | (int)(bytes[NODE3_START+2]) << 8
                | (int)(bytes[NODE3_START+3]);
    }

    // Object Inherited Methods

    /**
     * Returns a {@code String} object representing this {@code Uuid6}.
     *
     * <p> The Uuid6 string representation is as described by this BNF:
     * <blockquote><pre>
     * {@code
     * Uuid6                   = <time_stamp> "-"
     *                          <version_and_variant> "-"
     *                          <random> "-"
     *                          <node0> "-" <node1> "-" <node2> "-" <node3>
     * time_stamp             = 6*<hexOctet>
     * version_and_variant    = 2*<hexOctet>
     * random                 = 4*<hexOctet>
     * node0                  = 4*<hexOctet>
     * node1                  = 4*<hexOctet>
     * node2                  = 4*<hexOctet>
     * node3                  = 4*<hexOctet>
     * hexOctet               = <hexDigit><hexDigit>
     * hexDigit               =
     *       "0" | "1" | "2" | "3" | "4" | "5" | "6" | "7" | "8" | "9"
     *       | "a" | "b" | "c" | "d" | "e" | "f"
     *       | "A" | "B" | "C" | "D" | "E" | "F"
     * }</pre></blockquote>
     *
     * @return  A string representation of this {@code Uuid6}
     */
    @Override
    public String toString() {
        return formatHexByte(bytes[STAMP_START]) + formatHexByte(bytes[STAMP_START+1]) + formatHexByte(bytes[STAMP_START+2]) + formatHexByte(bytes[STAMP_START+3]) + formatHexByte(bytes[STAMP_START+4]) + formatHexByte(bytes[STAMP_START+5])
                + "-" + formatHexByte(bytes[VERSION_AND_VARIANT_START]) + formatHexByte(bytes[VERSION_AND_VARIANT_START+1])
                + "-" + formatHexByte(bytes[RANDOM_START]) + formatHexByte(bytes[RANDOM_START+1]) + formatHexByte(bytes[RANDOM_START+2]) + formatHexByte(bytes[RANDOM_START+3])
                + "-" + formatHexByte(bytes[NODE0_START]) + formatHexByte(bytes[NODE0_START+1]) + formatHexByte(bytes[NODE0_START+2]) + formatHexByte(bytes[NODE0_START+3])
                + "-" + formatHexByte(bytes[NODE1_START]) + formatHexByte(bytes[NODE1_START+1]) + formatHexByte(bytes[NODE1_START+2]) + formatHexByte(bytes[NODE1_START+3])
                + "-" + formatHexByte(bytes[NODE2_START]) + formatHexByte(bytes[NODE2_START+1]) + formatHexByte(bytes[NODE2_START+2]) + formatHexByte(bytes[NODE2_START+3])
                + "-" + formatHexByte(bytes[NODE3_START]) + formatHexByte(bytes[NODE3_START+1]) + formatHexByte(bytes[NODE3_START+2]) + formatHexByte(bytes[NODE3_START+3]);
    }

    /**
     * Returns a hash code for this {@code Uuid6}.
     *
     * @return  A hash code value for this {@code Uuid6}
     */
    @Override
    public int hashCode() {
        return Arrays.hashCode(bytes);
    }

    /**
     * Compares this object to the specified object.  The result is {@code
     * true} if and only if the argument is not {@code null}, is a {@code Uuid6}
     * object, has the same variant, and contains the same value, bit for bit,
     * as this {@code Uuid6}.
     *
     * @param  obj
     *         The object to be compared
     *
     * @return  {@code true} if the objects are the same; {@code false}
     *          otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if ((null == obj) || (obj.getClass() != GiAIUuid6.class))
            return false;
        GiAIUuid6 id = (GiAIUuid6)obj;
        if (this == id) return true;
        return Arrays.equals(bytes, id.bytes);
    }

    // Comparison Operations

    /**
     * Compares this Uuid6 with the specified Uuid6.
     *
     * <p> The first of two Uuid6s is greater than the second if the most
     * significant field in which the Uuid6s differ is greater for the first
     * Uuid6.
     *
     * @param  val
     *         {@code Uuid6} to which this {@code Uuid6} is to be compared
     *
     * @return  -1, 0 or 1 as this {@code Uuid6} is less than, equal to, or
     *          greater than {@code val}
     *
     */
    @Override
    public int compareTo(GiAIUuid6 val) {
        if (val == null) {
            return 1;
        }
        if (this == val) {
            return 0;
        }
        return Arrays.compare(bytes, val.bytes);
    }
}
