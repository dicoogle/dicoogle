/**
 * Copyright (C) 2014  Universidade de Aveiro, DETI/IEETA, Bioinformatics Group - http://bioinformatics.ua.pt/
 *
 * This file is part of Dicoogle/dicoogle.
 *
 * Dicoogle/dicoogle is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Dicoogle/dicoogle is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with Dicoogle.  If not, see <http://www.gnu.org/licenses/>.
 */

package pt.ua.dicoogle.server.queryretrieve;

import static org.junit.Assert.assertEquals;

import java.util.GregorianCalendar;
import java.util.Locale;

import org.dcm4che2.data.BasicDicomObject;
import org.dcm4che2.data.DicomObject;
import org.dcm4che2.data.Tag;
import org.dcm4che2.data.UID;
import org.dcm4che2.data.VR;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import pt.ua.dicoogle.core.exceptions.CFindNotSupportedException;

public class CFindBuilderTest {
    private Locale defaultLocale;

    @Before
    public void setLocale() {
        defaultLocale = Locale.getDefault();
        // weeks here belong to the year holding most of their days,
        // so 1 January 2027 is still in week year 2026
        Locale.setDefault(Locale.GERMANY);
    }

    @After
    public void restoreLocale() {
        Locale.setDefault(defaultLocale);
    }

    @Test
    public void testOpenEndedStudyDateEndsToday() throws CFindNotSupportedException {
        DicomObject key = new BasicDicomObject();
        key.putString(Tag.StudyDate, VR.DA, "20260601-");
        DicomObject rsp = new BasicDicomObject();
        rsp.putString(Tag.AffectedSOPClassUID, VR.UI, UID.StudyRootQueryRetrieveInformationModelFIND);

        CFindBuilder builder = new CFindBuilder(key, rsp, new GregorianCalendar(2027, 0, 1).getTime());

        assertEquals("StudyDate:[20260601 TO 20270101]", builder.getQueryString());
    }
}
