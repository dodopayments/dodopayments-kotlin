// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.blocking.payouts.breakup

import com.dodopayments.api.core.ClientOptions
import com.dodopayments.api.core.RequestOptions
import com.dodopayments.api.core.http.HttpResponse
import com.dodopayments.api.core.http.HttpResponseFor
import com.dodopayments.api.models.payouts.breakup.details.DetailDownloadCsvParams
import com.dodopayments.api.models.payouts.breakup.details.DetailDownloadXlsxParams
import com.dodopayments.api.models.payouts.breakup.details.DetailListPage
import com.dodopayments.api.models.payouts.breakup.details.DetailListParams
import com.google.errorprone.annotations.MustBeClosed

interface DetailService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: (ClientOptions.Builder) -> Unit): DetailService

    /**
     * Returns paginated individual balance ledger entries for a payout. Each entry is converted
     * into the payout's currency at the rate the payout settled at. Supports pagination via
     * `page_size` (default 10, max 100) and `page_number` (default 0) query parameters. A
     * settlement batch payout shows a row in the payout currency at its native amount, and a row in
     * a different currency at the mid-market rate of the payout's conversion. The
     * `currency_conversion` line holds only the conversion fee. `unattributed` is the payout amount
     * less the sum of its rows in the payout currency.
     */
    fun list(
        payoutId: String,
        params: DetailListParams = DetailListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): DetailListPage = list(params.toBuilder().payoutId(payoutId).build(), requestOptions)

    /** @see list */
    fun list(
        params: DetailListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): DetailListPage

    /** @see list */
    fun list(payoutId: String, requestOptions: RequestOptions): DetailListPage =
        list(payoutId, DetailListParams.none(), requestOptions)

    /**
     * Downloads the complete payout breakup as a CSV file. Each row represents a balance ledger
     * entry with columns: Ledger ID, Event Type, Original Amount, Original Currency, Reference
     * Object ID, Description, Created At, USD Equivalent Amount, and Payout Currency Amount. A
     * settlement batch payout shows a row in the payout currency at its native amount, and a row in
     * a different currency at the mid-market rate of the payout's conversion. The
     * `currency_conversion` line holds only the conversion fee.
     */
    fun downloadCsv(
        payoutId: String,
        params: DetailDownloadCsvParams = DetailDownloadCsvParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ) = downloadCsv(params.toBuilder().payoutId(payoutId).build(), requestOptions)

    /** @see downloadCsv */
    fun downloadCsv(
        params: DetailDownloadCsvParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    )

    /** @see downloadCsv */
    fun downloadCsv(payoutId: String, requestOptions: RequestOptions) =
        downloadCsv(payoutId, DetailDownloadCsvParams.none(), requestOptions)

    /**
     * Downloads the complete payout breakup as an XLSX workbook. The workbook has the same 9
     * columns and rows as the CSV download. A null value is an empty cell. A breakup over 100000
     * rows is refused with a 422.
     */
    @MustBeClosed
    fun downloadXlsx(
        payoutId: String,
        params: DetailDownloadXlsxParams = DetailDownloadXlsxParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): HttpResponse = downloadXlsx(params.toBuilder().payoutId(payoutId).build(), requestOptions)

    /** @see downloadXlsx */
    @MustBeClosed
    fun downloadXlsx(
        params: DetailDownloadXlsxParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): HttpResponse

    /** @see downloadXlsx */
    @MustBeClosed
    fun downloadXlsx(payoutId: String, requestOptions: RequestOptions): HttpResponse =
        downloadXlsx(payoutId, DetailDownloadXlsxParams.none(), requestOptions)

    /** A view of [DetailService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: (ClientOptions.Builder) -> Unit): DetailService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /payouts/{payout_id}/breakup/details`, but is
         * otherwise the same as [DetailService.list].
         */
        @MustBeClosed
        fun list(
            payoutId: String,
            params: DetailListParams = DetailListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<DetailListPage> =
            list(params.toBuilder().payoutId(payoutId).build(), requestOptions)

        /** @see list */
        @MustBeClosed
        fun list(
            params: DetailListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<DetailListPage>

        /** @see list */
        @MustBeClosed
        fun list(
            payoutId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<DetailListPage> = list(payoutId, DetailListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /payouts/{payout_id}/breakup/details/csv`, but is
         * otherwise the same as [DetailService.downloadCsv].
         */
        @MustBeClosed
        fun downloadCsv(
            payoutId: String,
            params: DetailDownloadCsvParams = DetailDownloadCsvParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse = downloadCsv(params.toBuilder().payoutId(payoutId).build(), requestOptions)

        /** @see downloadCsv */
        @MustBeClosed
        fun downloadCsv(
            params: DetailDownloadCsvParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /** @see downloadCsv */
        @MustBeClosed
        fun downloadCsv(payoutId: String, requestOptions: RequestOptions): HttpResponse =
            downloadCsv(payoutId, DetailDownloadCsvParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /payouts/{payout_id}/breakup/details/xlsx`, but is
         * otherwise the same as [DetailService.downloadXlsx].
         */
        @MustBeClosed
        fun downloadXlsx(
            payoutId: String,
            params: DetailDownloadXlsxParams = DetailDownloadXlsxParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse =
            downloadXlsx(params.toBuilder().payoutId(payoutId).build(), requestOptions)

        /** @see downloadXlsx */
        @MustBeClosed
        fun downloadXlsx(
            params: DetailDownloadXlsxParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /** @see downloadXlsx */
        @MustBeClosed
        fun downloadXlsx(payoutId: String, requestOptions: RequestOptions): HttpResponse =
            downloadXlsx(payoutId, DetailDownloadXlsxParams.none(), requestOptions)
    }
}
