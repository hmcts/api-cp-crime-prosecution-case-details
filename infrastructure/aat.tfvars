api_mgmt_rg   = "rg-sps-platform-aat"
api_mgmt_name = "sps-api-mgmt-aat"

apim_product = {
  name                          = "cp-crime-prosecution-case-details"
  subscription_required         = true
  subscriptions_limit           = 20
  approval_required             = false
  published                     = true
  product_access_control_groups = ["developers", "administrators", "guests"]
}

entra_tenant_id = "db827888-77df-4707-b3d9-24a3dfe32889"
entra_client_id = "2503b36a-f7b6-493f-9957-402e9d02971a"

apis = {
  prosecutioncasedetails = {
    openapi_spec_path = "../src/main/resources/openapi/openapi-spec.yml"
    display_name      = "Crime Prosecution Case Details API (pcd)"
    path              = "amp/pcd"
    service_host      = "ccp-marketplace.prp.lv.cjscp"
    service_path      = "/pcd"
    revision          = "1"
  }
}

# Token exchange to CP prp (CP live directory 77f54315-…): set once amp-cpaccess-consumer-aat has
# app.read on spn_amp_api_pcd_publisher in mpd and the mpd publisher client id is known.
# Until then aat passes the stg token through and prp answers 401.
token_exchange = null
